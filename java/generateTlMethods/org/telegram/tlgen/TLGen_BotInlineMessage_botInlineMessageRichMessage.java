// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

public final class TLGen_BotInlineMessage_botInlineMessageRichMessage extends TLGen_BotInlineMessage {
    public static final int constructor = 0xa617e7b;

    private int flags;

    @Override
    public String getName() {
        return "botInlineMessageRichMessage";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_2)) {
            reply_markup = TLRPC.ReplyMarkup.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        rich_message = TLGen_RichMessage.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_2)) {
            reply_markup.serializeToStream(stream);
        }
        rich_message.serializeToStream(stream);
    }
}
