// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

public final class TLGen_payments_PaymentReceipt_paymentReceiptStars extends TLGen_payments_PaymentReceipt {
    public static final int constructor = 0xdabbf83a;

    private int flags;

    @Override
    public String getName() {
        return "payments.paymentReceiptStars";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        date = stream.readInt32(exception);
        bot_id = stream.readInt64(exception);
        title = stream.readString(exception);
        description = stream.readString(exception);
        if (hasFlag(flags, FLAG_2)) {
            photo = TLGen_WebDocument.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        invoice = TLGen_Invoice.TLdeserialize(stream, stream.readInt32(exception), exception);
        currency = stream.readString(exception);
        total_amount = stream.readInt64(exception);
        transaction_id = stream.readString(exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_2, photo != null);
        stream.writeInt32(flags);
        stream.writeInt32(date);
        stream.writeInt64(bot_id);
        stream.writeString(title);
        stream.writeString(description);
        if (hasFlag(flags, FLAG_2)) {
            photo.serializeToStream(stream);
        }
        invoice.serializeToStream(stream);
        stream.writeString(currency);
        stream.writeInt64(total_amount);
        stream.writeString(transaction_id);
        Vector.serialize(stream, users);
    }
}
