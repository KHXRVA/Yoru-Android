package com.khxrva.yoru.sync;

import android.text.TextUtils;
import android.util.Base64;

import com.radolyn.ayugram.AyuConstants;
import com.radolyn.ayugram.AyuSaveExclusions;
import com.radolyn.ayugram.AyuUtils;
import com.radolyn.ayugram.database.AyuData;
import com.radolyn.ayugram.database.entities.AyuMessageBase;
import com.radolyn.ayugram.database.entities.DeletedMessage;
import com.radolyn.ayugram.database.entities.EditedMessage;
import com.radolyn.ayugram.messages.AyuMessagesController;
import com.radolyn.ayugram.messages.AyuSavePreferences;
import com.radolyn.ayugram.utils.AyuMessageUtils;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ChatObject;
import org.telegram.messenger.ContactsController;
import org.telegram.messenger.DialogObject;
import org.telegram.messenger.FileLoader;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.UserConfig;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.*;

import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

final class YoruSyncMessages {

    private static final int MAX_VERSIONS = 10;

    private YoruSyncMessages() {
    }

    static String peerText(TLGen_Peer peer) {
        if (peer instanceof TLGen_Peer_peerUser) {
            return "u" + peer.user_id;
        } else if (peer instanceof TLGen_Peer_peerChat) {
            return "g" + peer.chat_id;
        } else if (peer instanceof TLGen_Peer_peerChannel) {
            return "c" + peer.channel_id;
        }
        return null;
    }

    private static String dialogText(int account, long dialogId, TLGen_Peer peer) {
        if (dialogId > 0) {
            return "u" + dialogId;
        }
        TLGen_Chat chat = chat(account, -dialogId);
        boolean channel = chat != null ? ChatObject.isChannel(chat) : peer instanceof TLGen_Peer_peerChannel;
        return (channel ? "c" : "g") + -dialogId;
    }

    static long dialogId(String text) {
        if (text == null || text.length() < 2) {
            return 0;
        }
        try {
            long id = Long.parseLong(text.substring(1));
            char kind = text.charAt(0);
            return id <= 0 ? 0 : kind == 'u' ? id : kind == 'g' || kind == 'c' ? -id : 0;
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private static TLGen_User user(int account, long id) {
        TLGen_User user = MessagesController.getInstance(account).getUser(id);
        return user != null ? user : MessagesStorage.getInstance(account).getUserSync(id);
    }

    private static TLGen_Chat chat(int account, long id) {
        TLGen_Chat chat = MessagesController.getInstance(account).getChat(id);
        return chat != null ? chat : MessagesStorage.getInstance(account).getChatSync(id);
    }

    private static String peerName(int account, long dialogId) {
        if (dialogId > 0) {
            TLGen_User user = user(account, dialogId);
            return user == null ? null : ContactsController.formatName(user);
        }
        TLGen_Chat chat = dialogId < 0 ? chat(account, -dialogId) : null;
        return chat == null ? null : chat.title;
    }

    static JSONArray entities(List<TLRPC.MessageEntity> source) throws JSONException {
        JSONArray result = new JSONArray();
        for (int i = 0; source != null && i < source.size(); i++) {
            TLRPC.MessageEntity entity = source.get(i);
            JSONObject value = new JSONObject();
            String type;
            if (entity instanceof TLRPC.TL_messageEntityBold) {
                type = "bold";
            } else if (entity instanceof TLRPC.TL_messageEntityItalic) {
                type = "italic";
            } else if (entity instanceof TLRPC.TL_messageEntityUnderline) {
                type = "underline";
            } else if (entity instanceof TLRPC.TL_messageEntityStrike) {
                type = "strike";
            } else if (entity instanceof TLRPC.TL_messageEntitySpoiler) {
                type = "spoiler";
            } else if (entity instanceof TLRPC.TL_messageEntityCode) {
                type = "code";
            } else if (entity instanceof TLRPC.TL_messageEntityPre) {
                type = "pre";
                value.putOpt("u", entity.language);
            } else if (entity instanceof TLRPC.TL_messageEntityBlockquote) {
                type = entity.collapsed ? "quoteCollapsed" : "quote";
            } else if (entity instanceof TLRPC.TL_messageEntityTextUrl) {
                type = "link";
                value.putOpt("u", entity.url);
            } else if (entity instanceof TLRPC.TL_messageEntityUrl) {
                type = "url";
            } else if (entity instanceof TLRPC.TL_messageEntityEmail) {
                type = "email";
            } else if (entity instanceof TLRPC.TL_messageEntityPhone) {
                type = "phone";
            } else if (entity instanceof TLRPC.TL_messageEntityHashtag) {
                type = "hashtag";
            } else if (entity instanceof TLRPC.TL_messageEntityCashtag) {
                type = "cashtag";
            } else if (entity instanceof TLRPC.TL_messageEntityBotCommand) {
                type = "command";
            } else if (entity instanceof TLRPC.TL_messageEntityMention) {
                type = "mention";
            } else if (entity instanceof TLRPC.TL_messageEntityMentionName mention) {
                type = "user";
                value.put("id", String.valueOf(mention.user_id));
            } else if (entity instanceof TLRPC.TL_messageEntityCustomEmoji emoji) {
                type = "emoji";
                value.put("id", String.valueOf(emoji.document_id));
            } else if (entity instanceof TLRPC.TL_messageEntityBankCard) {
                type = "card";
            } else {
                continue;
            }
            result.put(value.put("t", type).put("o", entity.offset).put("l", entity.length));
        }
        return result;
    }

    static ArrayList<TLRPC.MessageEntity> entities(JSONArray source, int length) {
        ArrayList<TLRPC.MessageEntity> result = new ArrayList<>();
        for (int i = 0; source != null && i < source.length(); i++) {
            JSONObject value = source.optJSONObject(i);
            if (value == null) {
                continue;
            }
            int offset = value.optInt("o", -1);
            int count = value.optInt("l");
            if (offset < 0 || count <= 0 || count > length - offset) {
                continue;
            }
            TLRPC.MessageEntity entity = entity(value);
            if (entity != null) {
                entity.offset = offset;
                entity.length = count;
                result.add(entity);
            }
        }
        return result;
    }

    private static TLRPC.MessageEntity entity(JSONObject value) {
        switch (value.optString("t")) {
            case "bold":
                return new TLRPC.TL_messageEntityBold();
            case "italic":
                return new TLRPC.TL_messageEntityItalic();
            case "underline":
                return new TLRPC.TL_messageEntityUnderline();
            case "strike":
                return new TLRPC.TL_messageEntityStrike();
            case "spoiler":
                return new TLRPC.TL_messageEntitySpoiler();
            case "code":
                return new TLRPC.TL_messageEntityCode();
            case "pre": {
                TLRPC.TL_messageEntityPre entity = new TLRPC.TL_messageEntityPre();
                entity.language = value.optString("u");
                return entity;
            }
            case "quote":
            case "quoteCollapsed": {
                TLRPC.TL_messageEntityBlockquote entity = new TLRPC.TL_messageEntityBlockquote();
                entity.collapsed = "quoteCollapsed".equals(value.optString("t"));
                return entity;
            }
            case "url":
                return new TLRPC.TL_messageEntityUrl();
            case "link": {
                TLRPC.TL_messageEntityTextUrl entity = new TLRPC.TL_messageEntityTextUrl();
                entity.url = value.optString("u");
                return entity;
            }
            case "email":
                return new TLRPC.TL_messageEntityEmail();
            case "phone":
                return new TLRPC.TL_messageEntityPhone();
            case "hashtag":
                return new TLRPC.TL_messageEntityHashtag();
            case "cashtag":
                return new TLRPC.TL_messageEntityCashtag();
            case "command":
                return new TLRPC.TL_messageEntityBotCommand();
            case "mention":
                return new TLRPC.TL_messageEntityMention();
            case "user": {
                TLRPC.TL_messageEntityMentionName entity = new TLRPC.TL_messageEntityMentionName();
                entity.user_id = parseLong(value.optString("id"));
                return entity.user_id > 0 ? entity : null;
            }
            case "emoji": {
                TLRPC.TL_messageEntityCustomEmoji entity = new TLRPC.TL_messageEntityCustomEmoji();
                entity.document_id = parseLong(value.optString("id"));
                return entity.document_id != 0 ? entity : null;
            }
            case "card":
                return new TLRPC.TL_messageEntityBankCard();
            default:
                return null;
        }
    }

    private static long parseLong(String text) {
        try {
            return Long.parseLong(text);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private static ArrayList<TLRPC.MessageEntity> readEntities(byte[] data) {
        return AyuMessageUtils.deserializeMultiple(data, buffer -> TLRPC.MessageEntity.TLdeserialize(buffer, buffer.readInt32(false), false));
    }

    private static JSONArray versions(List<EditedMessage> revisions) throws JSONException {
        JSONArray result = new JSONArray();
        int count = revisions == null ? 0 : revisions.size();
        for (int i = Math.max(0, count - MAX_VERSIONS); i < count; i++) {
            result.put(version(revisions.get(i)));
        }
        return result;
    }

    private static int versionDate(AyuMessageBase revision) {
        return revision.editDate != 0 ? revision.editDate : revision.date;
    }

    private static JSONObject version(EditedMessage revision) throws JSONException {
        JSONObject result = new JSONObject().put("date", versionDate(revision)).put("text", revision.text == null ? "" : revision.text);
        JSONArray entities = entities(readEntities(revision.textEntities));
        return entities.length() == 0 ? result : result.put("ent", entities);
    }

    static JSONObject deletedEvent(int account, TLRPC.Message message, DeletedMessage saved, long maxFileSize) {
        long dialogId = saved.dialogId;
        if (saved.messageId <= 0 || dialogId == 0 || DialogObject.isEncryptedDialog(dialogId) || dialogId == saved.userId) {
            return null;
        }
        try {
            JSONObject event = new JSONObject().put("t", "del").put("chat", dialogText(account, dialogId, message.peer_id)).put("id", saved.messageId);
            event.put("date", saved.date).put("del", saved.entityCreateDate);
            TLGen_Peer from = message.from_id;
            long fromId = from != null ? DialogObject.getPeerDialogId(from) : dialogId > 0 && message.out ? saved.userId : dialogId;
            event.putOpt("from", from != null ? peerText(from) : fromId > 0 ? "u" + fromId : event.getString("chat"));
            event.putOpt("name", peerName(account, fromId));
            if (message.out) {
                event.put("out", true);
            }
            event.put("text", saved.text == null ? "" : saved.text);
            JSONArray entities = entities(message.entities);
            if (entities.length() > 0) {
                event.put("ent", entities);
            }
            TLRPC.MessageReplyHeader reply = message.reply_to;
            if (reply != null && reply.reply_to_msg_id > 0 && (reply.reply_to_peer_id == null || DialogObject.getPeerDialogId(reply.reply_to_peer_id) == dialogId)) {
                event.put("reply", reply.reply_to_msg_id);
            }
            if (message.fwd_from != null) {
                String name = message.fwd_from.from_id != null ? peerName(account, DialogObject.getPeerDialogId(message.fwd_from.from_id)) : null;
                event.putOpt("fwd", name != null ? name : message.fwd_from.from_name != null ? message.fwd_from.from_name : message.fwd_from.post_author);
            }
            if (saved.groupedId != 0) {
                event.put("group", String.valueOf(saved.groupedId));
            }
            if (saved.topicId != 0) {
                event.put("topic", String.valueOf(saved.topicId));
            }
            JSONArray edits = versions(AyuData.getEditedMessageDao().getAllRevisions(saved.userId, dialogId, saved.messageId));
            if (edits.length() > 0) {
                event.put("edits", edits);
            }
            JSONObject media = media(message);
            if (media != null) {
                File file = mediaFile(account, saved);
                long size = file != null ? file.length() : media.optLong("size");
                media.put("size", size).put("has", file != null && maxFileSize > 0 && size <= maxFileSize);
                event.put("media", media);
            }
            return event;
        } catch (Exception e) {
            FileLog.e(e);
            return null;
        }
    }

    static JSONObject editedEvent(int account, TLRPC.Message message, EditedMessage revision) {
        long dialogId = revision.dialogId;
        if (revision.messageId <= 0 || dialogId == 0 || DialogObject.isEncryptedDialog(dialogId) || dialogId == revision.userId) {
            return null;
        }
        try {
            return new JSONObject().put("t", "edit").put("chat", dialogText(account, dialogId, message.peer_id)).put("id", revision.messageId).put("edits", new JSONArray().put(version(revision)));
        } catch (Exception e) {
            FileLog.e(e);
            return null;
        }
    }

    private static String thumbnail(ArrayList<TLRPC.PhotoSize> sizes) {
        for (int i = 0; sizes != null && i < sizes.size(); i++) {
            TLRPC.PhotoSize size = sizes.get(i);
            if (size instanceof TLRPC.TL_photoStrippedSize && size.bytes != null) {
                return Base64.encodeToString(size.bytes, Base64.NO_WRAP);
            }
        }
        return null;
    }

    private static JSONObject media(TLRPC.Message message) throws JSONException {
        TLRPC.MessageMedia media = message.media;
        if (media instanceof TLRPC.TL_messageMediaPhoto && media.photo != null) {
            JSONObject result = new JSONObject().put("kind", "photo");
            TLRPC.PhotoSize size = FileLoader.getClosestPhotoSizeWithSize(media.photo.sizes, AndroidUtilities.getPhotoSize());
            if (size != null) {
                result.put("w", size.w).put("h", size.h).put("size", (long) size.size);
            }
            return result.putOpt("thumb", thumbnail(media.photo.sizes));
        }
        TLRPC.Document document = media instanceof TLRPC.TL_messageMediaDocument ? media.document : null;
        if (document == null) {
            return null;
        }
        String kind = MessageObject.isRoundVideoDocument(document) ? "round"
                : MessageObject.isVoiceDocument(document) ? "voice"
                : MessageObject.isMusicDocument(document) ? "audio"
                : MessageObject.isStickerDocument(document) || MessageObject.isAnimatedStickerDocument(document, true) || MessageObject.isVideoSticker(document) ? "sticker"
                : MessageObject.isGifDocument(document) ? "gif"
                : MessageObject.isVideoDocument(document) ? "video"
                : "file";
        JSONObject result = new JSONObject().put("kind", kind).put("size", document.size).putOpt("mime", document.mime_type);
        String name = FileLoader.getDocumentFileName(document);
        if (!TextUtils.isEmpty(name)) {
            result.put("name", name);
        }
        for (TLRPC.DocumentAttribute attribute : document.attributes) {
            if (attribute instanceof TLRPC.TL_documentAttributeVideo) {
                result.put("w", attribute.w).put("h", attribute.h).put("dur", attribute.duration);
            } else if (attribute instanceof TLRPC.TL_documentAttributeImageSize) {
                result.put("w", attribute.w).put("h", attribute.h);
            } else if (attribute instanceof TLRPC.TL_documentAttributeAudio) {
                result.put("dur", attribute.duration).putOpt("title", attribute.title).putOpt("perf", attribute.performer);
                if (attribute.waveform != null) {
                    result.put("wave", Base64.encodeToString(attribute.waveform, Base64.NO_WRAP));
                }
            } else if (attribute instanceof TLRPC.TL_documentAttributeSticker) {
                result.putOpt("alt", attribute.alt);
            }
        }
        return result.putOpt("thumb", thumbnail(document.thumbs));
    }

    private static TLRPC.MessageMedia readMedia(byte[] data) {
        if (data == null || data.length == 0) {
            return null;
        }
        NativeByteBuffer buffer = null;
        try {
            buffer = new NativeByteBuffer(data.length);
            buffer.put(ByteBuffer.wrap(data));
            buffer.rewind();
            return TLRPC.MessageMedia.TLdeserialize(buffer, buffer.readInt32(false), false);
        } catch (Exception e) {
            FileLog.e(e);
            return null;
        } finally {
            if (buffer != null) {
                buffer.reuse();
            }
        }
    }

    private static byte[] write(TLObject object) {
        NativeByteBuffer buffer = null;
        try {
            buffer = new NativeByteBuffer(object.getObjectSize());
            object.serializeToStream(buffer);
            buffer.rewind();
            byte[] result = new byte[buffer.buffer.remaining()];
            buffer.buffer.get(result);
            return result;
        } catch (Exception e) {
            FileLog.e(e);
            return null;
        } finally {
            if (buffer != null) {
                buffer.reuse();
            }
        }
    }

    static File mediaFile(int account, DeletedMessage saved) {
        if (!TextUtils.isEmpty(saved.mediaPath)) {
            File file = new File(saved.mediaPath);
            if (file.isFile()) {
                return file;
            }
        }
        TLRPC.MessageMedia media = readMedia(saved.documentSerialized);
        TLObject object = media == null ? null
                : media.document != null ? media.document
                : media.photo != null ? FileLoader.getClosestPhotoSizeWithSize(media.photo.sizes, AndroidUtilities.getPhotoSize())
                : null;
        if (object == null) {
            return null;
        }
        for (boolean cache : new boolean[]{false, true}) {
            File file = FileLoader.getInstance(account).getPathToAttach(object, cache);
            if (file != null && file.isFile() && file.length() > 0) {
                return file;
            }
        }
        return null;
    }

    static DeletedMessage saved(int account, String key) {
        int split = key.indexOf(':');
        long dialogId = split < 0 ? 0 : dialogId(key.substring(0, split));
        if (dialogId == 0) {
            return null;
        }
        List<Integer> ids = List.of((int) parseLong(key.substring(split + 1)));
        var found = AyuData.getDeletedMessageDao().getMessagesByIds(UserConfig.getInstance(account).getClientUserId(), dialogId, ids);
        return found == null || found.isEmpty() ? null : found.get(0).message;
    }

    static boolean apply(int account, JSONObject event) {
        long userId = UserConfig.getInstance(account).getClientUserId();
        long dialogId = dialogId(event.optString("chat"));
        int id = event.optInt("id");
        if (dialogId == 0 || id <= 0 || dialogId == userId || !AyuSaveExclusions.isSavingAllowedFor(account, dialogId, 0)) {
            return false;
        }
        if (dialogId > 0 ? user(account, dialogId) == null : chat(account, -dialogId) == null) {
            return false;
        }
        DeletedMessage saved = saved(account, event.optString("chat") + ":" + id);
        TLRPC.Message local = MessagesStorage.getInstance(account).getMessage(dialogId, id);
        boolean changed = mergeVersions(userId, dialogId, id, event.optJSONArray("edits"), saved, local);
        if ("del".equals(event.optString("t")) && saved == null) {
            int deleted = event.optInt("del", event.optInt("date"));
            if (local != null) {
                local.dialog_id = dialogId;
                AyuMessagesController.getInstance().onMessageDeleted(new AyuSavePreferences(local, account, dialogId, AyuSavePreferences.resolveTopicId(account, local, dialogId), id, deleted));
            } else {
                insert(account, userId, dialogId, id, deleted, event);
                ArrayList<Integer> ids = new ArrayList<>(List.of(id));
                AndroidUtilities.runOnUIThread(() -> NotificationCenter.getInstance(account).postNotificationName(AyuConstants.MESSAGES_DELETED_NOTIFICATION, dialogId, ids, deleted));
            }
        } else if (changed) {
            AndroidUtilities.runOnUIThread(() -> NotificationCenter.getInstance(account).postNotificationName(AyuConstants.MESSAGE_EDITED_NOTIFICATION, dialogId, id));
        }
        return true;
    }

    private static boolean mergeVersions(long userId, long dialogId, int id, JSONArray versions, DeletedMessage saved, TLRPC.Message local) {
        if (versions == null || versions.length() == 0) {
            return false;
        }
        List<EditedMessage> known = AyuData.getEditedMessageDao().getAllRevisions(userId, dialogId, id);
        String current = saved != null ? saved.text : local != null ? local.message : null;
        boolean changed = false;
        for (int i = 0; i < versions.length(); i++) {
            JSONObject version = versions.optJSONObject(i);
            if (version == null) {
                continue;
            }
            String text = version.optString("text");
            int date = version.optInt("date");
            boolean exists = text.equals(current);
            for (int a = 0; known != null && a < known.size(); a++) {
                exists = exists || versionDate(known.get(a)) == date && TextUtils.equals(known.get(a).text, text);
            }
            if (exists) {
                continue;
            }
            EditedMessage revision = new EditedMessage();
            revision.userId = userId;
            revision.dialogId = dialogId;
            revision.messageId = id;
            revision.peerId = dialogId;
            revision.fromId = saved != null ? saved.fromId : local != null ? MessageObject.getPeerId(local.from_id) : 0;
            revision.flags = saved != null ? saved.flags : local != null ? local.flags : 0;
            revision.date = saved != null ? saved.date : local != null ? local.date : date;
            revision.editDate = date;
            revision.entityCreateDate = date;
            revision.text = text;
            revision.textEntities = AyuMessageUtils.serializeMultiple(entities(version.optJSONArray("ent"), text.length()));
            AyuData.getEditedMessageDao().insert(revision);
            changed = true;
        }
        return changed;
    }

    private static void insert(int account, long userId, long dialogId, int id, int deleted, JSONObject event) {
        DeletedMessage message = new DeletedMessage();
        String text = event.optString("text");
        message.userId = userId;
        message.dialogId = dialogId;
        message.peerId = dialogId;
        message.messageId = id;
        message.date = event.optInt("date");
        message.entityCreateDate = deleted;
        message.text = text;
        message.textEntities = AyuMessageUtils.serializeMultiple(entities(event.optJSONArray("ent"), text.length()));
        message.groupedId = parseLong(event.optString("group"));
        message.fromId = dialogId(event.optString("from"));
        if (event.optBoolean("out")) {
            message.flags |= 2;
        }
        if (message.fromId != 0) {
            message.flags |= 256;
            rememberAuthor(account, message.fromId, event.optString("name"));
        }
        if (MessagesController.getInstance(account).isForum(dialogId)) {
            message.topicId = parseLong(event.optString("topic"));
        }
        if (event.has("fwd")) {
            message.flags |= 4;
            message.fwdFlags = 32;
            message.fwdName = event.optString("fwd");
            message.fwdDate = message.date;
        }
        if (event.optInt("reply") > 0) {
            message.flags |= 8;
            message.replyFlags = 16;
            message.replyMessageId = event.optInt("reply");
        }
        applyMedia(message, event.optJSONObject("media"));
        AyuData.getDeletedMessageDao().insert(message);
    }

    private static void rememberAuthor(int account, long id, String name) {
        if (id <= 0 || TextUtils.isEmpty(name) || user(account, id) != null) {
            return;
        }
        TLGen_User_user user = new TLGen_User_user();
        user.id = id;
        user.first_name = name;
        user.min = true;
        user.flags = 2 | (1 << 20);
        ArrayList<TLGen_User> users = new ArrayList<>();
        users.add(user);
        MessagesStorage.getInstance(account).putUsersAndChats(users, null, true, true);
        AndroidUtilities.runOnUIThread(() -> MessagesController.getInstance(account).putUser(user, true));
    }

    private static void applyMedia(DeletedMessage message, JSONObject source) {
        if (source == null) {
            return;
        }
        String kind = source.optString("kind");
        int width = Math.max(1, source.optInt("w"));
        int height = Math.max(1, source.optInt("h"));
        byte[] thumbnail = null;
        try {
            thumbnail = source.has("thumb") ? Base64.decode(source.optString("thumb"), Base64.DEFAULT) : null;
        } catch (IllegalArgumentException e) {
            FileLog.e(e);
        }
        ArrayList<TLRPC.PhotoSize> sizes = new ArrayList<>();
        if (thumbnail != null && thumbnail.length > 0) {
            TLRPC.TL_photoStrippedSize size = new TLRPC.TL_photoStrippedSize();
            size.type = "i";
            size.bytes = thumbnail;
            sizes.add(size);
        }
        if ("photo".equals(kind)) {
            TLRPC.TL_photo photo = new TLRPC.TL_photo();
            photo.id = YoruSyncKey.randomLong();
            photo.date = message.date;
            photo.file_reference = new byte[0];
            photo.sizes.addAll(sizes);
            TLRPC.TL_photoSize size = new TLRPC.TL_photoSize();
            size.type = "y";
            size.w = width;
            size.h = height;
            size.size = (int) source.optLong("size");
            photo.sizes.add(size);
            TLRPC.TL_messageMediaPhoto media = new TLRPC.TL_messageMediaPhoto();
            media.flags = 1;
            media.photo = photo;
            message.documentType = AyuConstants.DOCUMENT_TYPE_PHOTO;
            message.documentSerialized = write(media);
            return;
        }
        TLRPC.TL_document document = new TLRPC.TL_document();
        document.id = YoruSyncKey.randomLong();
        document.date = message.date;
        document.file_reference = new byte[0];
        document.size = source.optLong("size");
        document.thumbs.addAll(sizes);
        document.flags = sizes.isEmpty() ? 0 : 1;
        String mime = "application/octet-stream";
        if (!TextUtils.isEmpty(source.optString("name"))) {
            TLRPC.TL_documentAttributeFilename attribute = new TLRPC.TL_documentAttributeFilename();
            attribute.file_name = source.optString("name");
            document.attributes.add(attribute);
        }
        switch (kind) {
            case "video":
            case "round":
            case "gif": {
                TLRPC.TL_documentAttributeVideo attribute = new TLRPC.TL_documentAttributeVideo();
                attribute.w = width;
                attribute.h = height;
                attribute.duration = source.optDouble("dur", 0);
                attribute.round_message = "round".equals(kind);
                attribute.supports_streaming = !attribute.round_message;
                document.attributes.add(attribute);
                if ("gif".equals(kind)) {
                    document.attributes.add(new TLRPC.TL_documentAttributeAnimated());
                }
                mime = "video/mp4";
                break;
            }
            case "voice":
            case "audio": {
                TLRPC.TL_documentAttributeAudio attribute = new TLRPC.TL_documentAttributeAudio();
                attribute.voice = "voice".equals(kind);
                attribute.duration = source.optDouble("dur", 0);
                attribute.title = source.has("title") ? source.optString("title") : null;
                attribute.performer = source.has("perf") ? source.optString("perf") : null;
                attribute.flags = (attribute.title != null ? 1 : 0) | (attribute.performer != null ? 2 : 0);
                try {
                    if (source.has("wave")) {
                        attribute.waveform = Base64.decode(source.optString("wave"), Base64.DEFAULT);
                        attribute.flags |= 4;
                    }
                } catch (IllegalArgumentException e) {
                    FileLog.e(e);
                }
                document.attributes.add(attribute);
                mime = attribute.voice ? "audio/ogg" : "audio/mpeg";
                break;
            }
            case "sticker": {
                TLRPC.TL_documentAttributeSticker attribute = new TLRPC.TL_documentAttributeSticker();
                attribute.alt = source.optString("alt");
                attribute.stickerset = new TLGen_InputStickerSet_inputStickerSetEmpty();
                document.attributes.add(attribute);
                TLRPC.TL_documentAttributeImageSize size = new TLRPC.TL_documentAttributeImageSize();
                size.w = width;
                size.h = height;
                document.attributes.add(size);
                mime = "image/webp";
                break;
            }
        }
        document.mime_type = source.optString("mime", mime);
        TLRPC.TL_messageMediaDocument media = new TLRPC.TL_messageMediaDocument();
        media.flags = 1;
        media.document = document;
        message.documentType = AyuConstants.DOCUMENT_TYPE_FILE;
        message.mimeType = document.mime_type;
        message.documentSerialized = write(media);
        message.documentAttributesSerialized = AyuMessageUtils.serializeMultiple(document.attributes);
        message.thumbsSerialized = AyuMessageUtils.serializeMultiple(document.thumbs);
    }

    static boolean saveFile(int account, String key, File decrypted) {
        DeletedMessage saved = saved(account, key);
        if (saved == null) {
            return false;
        }
        TLRPC.MessageMedia media = readMedia(saved.documentSerialized);
        String name = media != null && media.document != null ? FileLoader.getDocumentFileName(media.document) : null;
        String extension = saved.documentType == AyuConstants.DOCUMENT_TYPE_PHOTO ? "jpg"
                : !TextUtils.isEmpty(name) && name.contains(".") ? AyuUtils.getExtension(name)
                : FileLoader.getExtensionByMimeType(saved.mimeType);
        String base = saved.documentType == AyuConstants.DOCUMENT_TYPE_PHOTO || TextUtils.isEmpty(name) ? "sync" : AyuUtils.removeExtension(name);
        extension = extension == null ? "" : extension.replace(".", "");
        String fileName = base.replaceAll("[\\\\/:*?\"<>|]", "_") + "@" + YoruSyncKey.randomId() + (extension.isEmpty() ? "" : "." + extension);
        File folder = AyuMessagesController.attachmentsPath;
        File target = new File(folder, fileName);
        if (!folder.isDirectory() && !folder.mkdirs() || !AyuUtils.moveOrCopyFile(decrypted, target)) {
            return false;
        }
        AyuData.getDeletedMessageDao().updateMediaPathIfEmpty(saved.userId, saved.dialogId, saved.messageId, target.getAbsolutePath());
        AyuMessagesController.trimAttachmentsFolderToLimit(target);
        ArrayList<Integer> ids = new ArrayList<>(List.of(saved.messageId));
        AndroidUtilities.runOnUIThread(() -> NotificationCenter.getInstance(account).postNotificationName(AyuConstants.MESSAGES_DELETED_NOTIFICATION, saved.dialogId, ids, saved.entityCreateDate));
        return true;
    }
}
