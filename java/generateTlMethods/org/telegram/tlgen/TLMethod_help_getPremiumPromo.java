// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

public final class TLMethod_help_getPremiumPromo extends TLMethod<TLRPC.TL_help_premiumPromo> {
    public static final int constructor = 0xb81b93d4;

    @Override
    public String getName() {
        return "help.getPremiumPromo";
    }

    @Override
    public TLRPC.TL_help_premiumPromo deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLRPC.TL_help_premiumPromo.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
