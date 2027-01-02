// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

public final class TLMethod_payments_checkGiftCode extends TLMethod<TLRPC.TL_payments_checkedGiftCode> {
    public static final int constructor = 0x8e51b4c1;

    public String slug;

    @Override
    public String getName() {
        return "payments.checkGiftCode";
    }

    @Override
    public TLRPC.TL_payments_checkedGiftCode deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLRPC.TL_payments_checkedGiftCode.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(slug);
    }
}
