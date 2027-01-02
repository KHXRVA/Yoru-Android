// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;

final class TLGen_InputStorePaymentPurpose_inputStorePaymentStarsTopup_layer212 extends TLGen_InputStorePaymentPurpose_inputStorePaymentStarsTopup {
    public static final int constructor = 0xdddd0f56;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        stars = stream.readInt64(exception);
        currency = stream.readString(exception);
        amount = stream.readInt64(exception);
    }
}
