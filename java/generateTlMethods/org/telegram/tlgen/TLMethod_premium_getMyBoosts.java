// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_premium_getMyBoosts extends TLMethod<TLGen_premium_MyBoosts> {
    public static final int constructor = 0xbe77b4a;

    @Override
    public String getName() {
        return "premium.getMyBoosts";
    }

    @Override
    public TLGen_premium_MyBoosts deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_premium_MyBoosts.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
