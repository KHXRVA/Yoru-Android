// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_premium_getBoostsStatus extends TLMethod<TLGen_premium_BoostsStatus> {
    public static final int constructor = 0x42f1f61;

    public TLGen_InputPeer peer;

    @Override
    public String getName() {
        return "premium.getBoostsStatus";
    }

    @Override
    public TLGen_premium_BoostsStatus deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_premium_BoostsStatus.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
    }
}
