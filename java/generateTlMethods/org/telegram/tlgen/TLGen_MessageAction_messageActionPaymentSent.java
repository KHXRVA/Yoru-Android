// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public class TLGen_MessageAction_messageActionPaymentSent extends TLGen_MessageAction {
    public static final int constructor = 0xc624b16e;

    public boolean recurring_used;
    public String invoice_slug;

    @Override
    public String getName() {
        return "messageActionPaymentSent";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        recurring_init = hasFlag(flags, FLAG_2);
        recurring_used = hasFlag(flags, FLAG_3);
        currency = stream.readString(exception);
        total_amount = stream.readInt64(exception);
        if (hasFlag(flags, FLAG_0)) {
            invoice_slug = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_4)) {
            subscription_until_date = stream.readInt32(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_2, recurring_init);
        flags = setFlag(flags, FLAG_3, recurring_used);
        stream.writeInt32(flags);
        stream.writeString(currency);
        stream.writeInt64(total_amount);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(invoice_slug);
        }
        if (hasFlag(flags, FLAG_4)) {
            stream.writeInt32(subscription_until_date);
        }
    }
}
