// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.Vector;

final class TLGen_Invoice_invoice_layer192 extends TLGen_Invoice_invoice {
    public static final int constructor = 0x5db95a15;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        flags &= ~FLAG_11;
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
    }
}
