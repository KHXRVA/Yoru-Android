// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

public final class TLGen_BotInlineMessage_botInlineMessageMediaInvoice extends TLGen_BotInlineMessage {
    public static final int constructor = 0x354a9b09;

    public int flags;
    public boolean shipping_address_requested;
    public boolean test;
    public String description;
    public TLGen_WebDocument photo;
    public String currency;
    public long total_amount;

    @Override
    public String getName() {
        return "botInlineMessageMediaInvoice";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        shipping_address_requested = hasFlag(flags, FLAG_1);
        test = hasFlag(flags, FLAG_3);
        title = stream.readString(exception);
        description = stream.readString(exception);
        if (hasFlag(flags, FLAG_0)) {
            photo = TLGen_WebDocument.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        currency = stream.readString(exception);
        total_amount = stream.readInt64(exception);
        if (hasFlag(flags, FLAG_2)) {
            reply_markup = TLRPC.ReplyMarkup.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, shipping_address_requested);
        flags = setFlag(flags, FLAG_3, test);
        stream.writeInt32(flags);
        stream.writeString(title);
        stream.writeString(description);
        if (hasFlag(flags, FLAG_0)) {
            photo.serializeToStream(stream);
        }
        stream.writeString(currency);
        stream.writeInt64(total_amount);
        if (hasFlag(flags, FLAG_2)) {
            reply_markup.serializeToStream(stream);
        }
    }
}
