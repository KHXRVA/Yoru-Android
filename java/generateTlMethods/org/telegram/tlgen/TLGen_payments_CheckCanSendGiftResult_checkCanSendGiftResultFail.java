// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

public final class TLGen_payments_CheckCanSendGiftResult_checkCanSendGiftResultFail extends TLGen_payments_CheckCanSendGiftResult {
    public static final int constructor = 0xd5e58274;

    public TLRPC.TL_textWithEntities reason;

    @Override
    public String getName() {
        return "payments.checkCanSendGiftResultFail";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        reason = TLRPC.TL_textWithEntities.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        reason.serializeToStream(stream);
    }
}
