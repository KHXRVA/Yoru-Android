// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_payments_StarsRevenueAdsAccountUrl extends TLObject {
    public static final int constructor = 0x394e7f21;

    public String url;

    public static TLGen_payments_StarsRevenueAdsAccountUrl TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_payments_StarsRevenueAdsAccountUrl result = TLGen_payments_StarsRevenueAdsAccountUrl.constructor != constructor ? null : new TLGen_payments_StarsRevenueAdsAccountUrl();
        return TLdeserialize("payments.starsRevenueAdsAccountUrl", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "payments.starsRevenueAdsAccountUrl";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        url = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(url);
    }
}
