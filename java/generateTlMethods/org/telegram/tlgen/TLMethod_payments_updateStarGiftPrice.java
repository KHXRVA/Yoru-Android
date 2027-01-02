// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_stars;

public final class TLMethod_payments_updateStarGiftPrice extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0xedbe6ccb;

    public TLGen_InputSavedStarGift stargift;
    public TL_stars.StarsAmount resell_amount;

    @Override
    public String getName() {
        return "payments.updateStarGiftPrice";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stargift.serializeToStream(stream);
        resell_amount.serializeToStream(stream);
    }
}
