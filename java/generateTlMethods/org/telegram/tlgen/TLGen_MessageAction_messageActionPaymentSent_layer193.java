// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;

final class TLGen_MessageAction_messageActionPaymentSent_layer193 extends TLGen_MessageAction_messageActionPaymentSent {
    public static final int constructor = 0x96163f56;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        flags &= ~FLAG_4;
        recurring_init = hasFlag(flags, FLAG_2);
        recurring_used = hasFlag(flags, FLAG_3);
        currency = stream.readString(exception);
        total_amount = stream.readInt64(exception);
        if (hasFlag(flags, FLAG_0)) {
            invoice_slug = stream.readString(exception);
        }
    }
}
