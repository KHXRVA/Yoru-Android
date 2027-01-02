// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

public final class TLGen_payments_PaymentForm_paymentFormStars extends TLGen_payments_PaymentForm {
    public static final int constructor = 0x7bf6b15c;

    private int flags;

    @Override
    public String getName() {
        return "payments.paymentFormStars";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        form_id = stream.readInt64(exception);
        bot_id = stream.readInt64(exception);
        title = stream.readString(exception);
        description = stream.readString(exception);
        if (hasFlag(flags, FLAG_5)) {
            photo = TLGen_WebDocument.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        invoice = TLGen_Invoice.TLdeserialize(stream, stream.readInt32(exception), exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_2, can_save_credentials);
        flags = setFlag(flags, FLAG_3, password_missing);
        stream.writeInt32(flags);
        stream.writeInt64(form_id);
        stream.writeInt64(bot_id);
        stream.writeString(title);
        stream.writeString(description);
        if (hasFlag(flags, FLAG_5)) {
            photo.serializeToStream(stream);
        }
        invoice.serializeToStream(stream);
        Vector.serialize(stream, users);
    }
}
