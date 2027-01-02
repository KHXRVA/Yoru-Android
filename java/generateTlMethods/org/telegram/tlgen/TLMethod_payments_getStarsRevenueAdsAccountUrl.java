// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_payments_getStarsRevenueAdsAccountUrl extends TLMethod<TLGen_payments_StarsRevenueAdsAccountUrl> {
    public static final int constructor = 0xd1d7efc5;

    public TLGen_InputPeer peer;

    @Override
    public String getName() {
        return "payments.getStarsRevenueAdsAccountUrl";
    }

    @Override
    public TLGen_payments_StarsRevenueAdsAccountUrl deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_payments_StarsRevenueAdsAccountUrl.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
    }
}
