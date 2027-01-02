// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_messages_saveDraft extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0xad0fa15c;

    public int flags;
    public boolean no_webpage;
    public boolean invert_media;
    public TLGen_InputReplyTo reply_to;
    public TLGen_InputPeer peer;
    public String message;
    public ArrayList<TLRPC.MessageEntity> entities = new ArrayList<>();
    public TLRPC.InputMedia media;
    public long effect;
    public TLGen_SuggestedPost suggested_post;
    public TLGen_InputRichMessage rich_message;

    @Override
    public String getName() {
        return "messages.saveDraft";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, no_webpage);
        flags = setFlag(flags, FLAG_6, invert_media);
        flags = setFlag(flags, FLAG_4, reply_to != null);
        flags = setFlag(flags, FLAG_3, entities != null && !entities.isEmpty());
        flags = setFlag(flags, FLAG_5, media != null);
        flags = setFlag(flags, FLAG_8, suggested_post != null);
        flags = setFlag(flags, FLAG_9, rich_message != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_4)) {
            reply_to.serializeToStream(stream);
        }
        peer.serializeToStream(stream);
        stream.writeString(message);
        if (hasFlag(flags, FLAG_3)) {
            Vector.serialize(stream, entities);
        }
        if (hasFlag(flags, FLAG_5)) {
            media.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_7)) {
            stream.writeInt64(effect);
        }
        if (hasFlag(flags, FLAG_8)) {
            suggested_post.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_9)) {
            rich_message.serializeToStream(stream);
        }
    }
}
