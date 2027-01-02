// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

public final class TLGen_BotInlineMessage_botInlineMessageText extends TLGen_BotInlineMessage {
    public static final int constructor = 0x8c7f65e2;

    private int flags;

    @Override
    public String getName() {
        return "botInlineMessageText";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        no_webpage = hasFlag(flags, FLAG_0);
        invert_media = hasFlag(flags, FLAG_3);
        message = stream.readString(exception);
        if (hasFlag(flags, FLAG_1)) {
            entities = Vector.deserialize(stream, TLRPC.MessageEntity::TLdeserialize, exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            reply_markup = TLRPC.ReplyMarkup.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, no_webpage);
        stream.writeInt32(flags);
        stream.writeString(message);
        if (hasFlag(flags, FLAG_1)) {
            Vector.serialize(stream, entities);
        }
        if (hasFlag(flags, FLAG_2)) {
            reply_markup.serializeToStream(stream);
        }
    }
}
