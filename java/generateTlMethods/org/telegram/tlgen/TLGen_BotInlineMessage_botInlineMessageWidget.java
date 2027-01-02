// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

public final class TLGen_BotInlineMessage_botInlineMessageWidget extends TLGen_BotInlineMessage {
    public static final int constructor = 0xbaa17834;

    private int flags;
    public int width;
    public int height;
    public byte[] payload;
    public String public_data;
    public long public_data_hash;
    public String chat_data;
    public long widget_id;

    @Override
    public String getName() {
        return "botInlineMessageWidget";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        invert_media = hasFlag(flags, FLAG_5);
        width = stream.readInt32(exception);
        height = stream.readInt32(exception);
        payload = stream.readByteArray(exception);
        if (hasFlag(flags, FLAG_0)) {
            public_data = stream.readString(exception);
            public_data_hash = stream.readInt64(exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            chat_data = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            reply_markup = TLRPC.ReplyMarkup.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_3)) {
            widget_id = stream.readInt64(exception);
        }
        message = stream.readString(exception);
        if (hasFlag(flags, FLAG_4)) {
            entities = Vector.deserialize(stream, TLRPC.MessageEntity::TLdeserialize, exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_5, invert_media);
        flags = setFlag(flags, FLAG_0, public_data != null);
        flags = setFlag(flags, FLAG_1, chat_data != null);
        flags = setFlag(flags, FLAG_2, reply_markup != null);
        flags = setFlag(flags, FLAG_3, widget_id != 0);
        stream.writeInt32(flags);
        stream.writeInt32(width);
        stream.writeInt32(height);
        stream.writeByteArray(payload);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(public_data);
            stream.writeInt64(public_data_hash);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeString(chat_data);
        }
        if (hasFlag(flags, FLAG_2)) {
            reply_markup.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_3)) {
            stream.writeInt64(widget_id);
        }
        stream.writeString(message);
        if (hasFlag(flags, FLAG_4)) {
            Vector.serialize(stream, entities);
        }
    }
}
