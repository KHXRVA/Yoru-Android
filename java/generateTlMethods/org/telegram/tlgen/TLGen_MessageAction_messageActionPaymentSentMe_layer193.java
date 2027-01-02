// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;

final class TLGen_MessageAction_messageActionPaymentSentMe_layer193 extends TLGen_MessageAction_messageActionPaymentSentMe {
    public static final int constructor = 0x8f31b327;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        flags &= ~FLAG_4;
        recurring_init = hasFlag(flags, FLAG_2);
        recurring_used = hasFlag(flags, FLAG_3);
        currency = stream.readString(exception);
        total_amount = stream.readInt64(exception);
        payload = stream.readByteArray(exception);
        if (hasFlag(flags, FLAG_0)) {
            info = TLGen_PaymentRequestedInfo.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            shipping_option_id = stream.readString(exception);
        }
        charge = TLGen_PaymentCharge.TLdeserialize(stream, stream.readInt32(exception), exception);
    }
}
