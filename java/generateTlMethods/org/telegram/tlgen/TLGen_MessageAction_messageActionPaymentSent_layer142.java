// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;

final class TLGen_MessageAction_messageActionPaymentSent_layer142 extends TLGen_MessageAction_messageActionPaymentSent {
    public static final int constructor = 0x40699cd0;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        currency = stream.readString(exception);
        total_amount = stream.readInt64(exception);
    }
}
