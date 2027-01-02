// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

public final class TLGen_payments_PaymentForm_paymentForm extends TLGen_payments_PaymentForm {
    public static final int constructor = 0xa0058751;

    private int flags;

    @Override
    public String getName() {
        return "payments.paymentForm";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        can_save_credentials = hasFlag(flags, FLAG_2);
        password_missing = hasFlag(flags, FLAG_3);
        form_id = stream.readInt64(exception);
        bot_id = stream.readInt64(exception);
        title = stream.readString(exception);
        description = stream.readString(exception);
        if (hasFlag(flags, FLAG_5)) {
            photo = TLGen_WebDocument.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        invoice = TLGen_Invoice.TLdeserialize(stream, stream.readInt32(exception), exception);
        provider_id = stream.readInt64(exception);
        url = stream.readString(exception);
        if (hasFlag(flags, FLAG_4)) {
            native_provider = stream.readString(exception);
            native_params = TLGen_DataJSON.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_6)) {
            additional_methods = Vector.deserialize(stream, TLGen_PaymentFormMethod::TLdeserialize, exception);
        }
        if (hasFlag(flags, FLAG_0)) {
            saved_info = TLGen_PaymentRequestedInfo.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            saved_credentials = Vector.deserialize(stream, TLGen_PaymentSavedCredentials::TLdeserialize, exception);
        }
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
        stream.writeInt64(provider_id);
        stream.writeString(url);
        if (hasFlag(flags, FLAG_4)) {
            stream.writeString(native_provider);
            native_params.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_6)) {
            Vector.serialize(stream, additional_methods);
        }
        if (hasFlag(flags, FLAG_0)) {
            saved_info.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_1)) {
            Vector.serialize(stream, saved_credentials);
        }
        Vector.serialize(stream, users);
    }
}
