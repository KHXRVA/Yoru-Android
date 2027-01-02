// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_help_getPromoData extends TLMethod<TLGen_help_PromoData> {
    public static final int constructor = 0xc0977421;

    @Override
    public String getName() {
        return "help.getPromoData";
    }

    @Override
    public TLGen_help_PromoData deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_help_PromoData.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
