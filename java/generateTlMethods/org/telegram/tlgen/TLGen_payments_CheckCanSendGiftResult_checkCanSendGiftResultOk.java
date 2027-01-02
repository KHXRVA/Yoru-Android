// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_payments_CheckCanSendGiftResult_checkCanSendGiftResultOk extends TLGen_payments_CheckCanSendGiftResult {
    public static final int constructor = 0x374fa7ad;

    @Override
    public String getName() {
        return "payments.checkCanSendGiftResultOk";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
