// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

public class TLGen_DraftMessage_draftMessage extends TLGen_DraftMessage {
    public static final int constructor = 0x9cb1d4fa;

    public boolean invert_media;
    public TLRPC.InputMedia media;

    @Override
    public String getName() {
        return "draftMessage";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        no_webpage = hasFlag(flags, FLAG_1);
        invert_media = hasFlag(flags, FLAG_6);
        if (hasFlag(flags, FLAG_4)) {
            reply_to = TLGen_InputReplyTo.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        message = stream.readString(exception);
        if (hasFlag(flags, FLAG_3)) {
            entities = Vector.deserialize(stream, TLRPC.MessageEntity::TLdeserialize, exception);
        }
        if (hasFlag(flags, FLAG_5)) {
            media = TLRPC.InputMedia.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        date = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_7)) {
            effect = stream.readInt64(exception);
        }
        if (hasFlag(flags, FLAG_8)) {
            suggested_post = TLGen_SuggestedPost.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_9)) {
            rich_message = TLGen_RichMessage.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_10)) {
            ai_style = TLGen_InputAiComposeStyle.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, no_webpage);
        flags = setFlag(flags, FLAG_6, invert_media);
        flags = setFlag(flags, FLAG_8, suggested_post != null);
        flags = setFlag(flags, FLAG_9, rich_message != null);
        flags = setFlag(flags, FLAG_10, ai_style != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_4)) {
            reply_to.serializeToStream(stream);
        }
        stream.writeString(message);
        if (hasFlag(flags, FLAG_3)) {
            Vector.serialize(stream, entities);
        }
        if (hasFlag(flags, FLAG_5)) {
            media.serializeToStream(stream);
        }
        stream.writeInt32(date);
        if (hasFlag(flags, FLAG_7)) {
            stream.writeInt64(effect);
        }
        if (hasFlag(flags, FLAG_8)) {
            suggested_post.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_9)) {
            rich_message.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_10)) {
            ai_style.serializeToStream(stream);
        }
    }
}
