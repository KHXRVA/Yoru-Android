// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

public class TLGen_Invoice_invoice extends TLGen_Invoice {
    public static final int constructor = 0x49ee584;

    @Override
    public String getName() {
        return "invoice";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        test = hasFlag(flags, FLAG_0);
        name_requested = hasFlag(flags, FLAG_1);
        phone_requested = hasFlag(flags, FLAG_2);
        email_requested = hasFlag(flags, FLAG_3);
        shipping_address_requested = hasFlag(flags, FLAG_4);
        flexible = hasFlag(flags, FLAG_5);
        phone_to_provider = hasFlag(flags, FLAG_6);
        email_to_provider = hasFlag(flags, FLAG_7);
        recurring = hasFlag(flags, FLAG_9);
        currency = stream.readString(exception);
        prices = Vector.deserialize(stream, TLGen_LabeledPrice::TLdeserialize, exception);
        if (hasFlag(flags, FLAG_8)) {
            max_tip_amount = stream.readInt64(exception);
            suggested_tip_amounts = Vector.deserializeLong(stream, exception);
        }
        if (hasFlag(flags, FLAG_10)) {
            terms_url = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_11)) {
            subscription_period = stream.readInt32(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, test);
        flags = setFlag(flags, FLAG_1, name_requested);
        flags = setFlag(flags, FLAG_2, phone_requested);
        flags = setFlag(flags, FLAG_3, email_requested);
        flags = setFlag(flags, FLAG_4, shipping_address_requested);
        flags = setFlag(flags, FLAG_5, flexible);
        flags = setFlag(flags, FLAG_6, phone_to_provider);
        flags = setFlag(flags, FLAG_7, email_to_provider);
        flags = setFlag(flags, FLAG_9, recurring);
        stream.writeInt32(flags);
        stream.writeString(currency);
        Vector.serialize(stream, prices);
        if (hasFlag(flags, FLAG_8)) {
            stream.writeInt64(max_tip_amount);
            Vector.serializeLong(stream, suggested_tip_amounts);
        }
        if (hasFlag(flags, FLAG_10)) {
            stream.writeString(terms_url);
        }
        if (hasFlag(flags, FLAG_11)) {
            stream.writeInt32(subscription_period);
        }
    }
}
