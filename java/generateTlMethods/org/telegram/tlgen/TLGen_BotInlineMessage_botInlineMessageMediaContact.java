// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

public class TLGen_BotInlineMessage_botInlineMessageMediaContact extends TLGen_BotInlineMessage {
    public static final int constructor = 0x18d1cdc2;

    public int flags;

    @Override
    public String getName() {
        return "botInlineMessageMediaContact";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        phone_number = stream.readString(exception);
        first_name = stream.readString(exception);
        last_name = stream.readString(exception);
        vcard = stream.readString(exception);
        if (hasFlag(flags, FLAG_2)) {
            reply_markup = TLRPC.ReplyMarkup.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        stream.writeString(phone_number);
        stream.writeString(first_name);
        stream.writeString(last_name);
        stream.writeString(vcard);
        if (hasFlag(flags, FLAG_2)) {
            reply_markup.serializeToStream(stream);
        }
    }
}
