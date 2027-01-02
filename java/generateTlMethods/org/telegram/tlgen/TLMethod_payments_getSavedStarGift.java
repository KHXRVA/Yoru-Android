// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_payments_getSavedStarGift extends TLMethod<TLGen_payments_SavedStarGifts> {
    public static final int constructor = 0xb455a106;

    public ArrayList<TLGen_InputSavedStarGift> stargift = new ArrayList<>();

    @Override
    public String getName() {
        return "payments.getSavedStarGift";
    }

    @Override
    public TLGen_payments_SavedStarGifts deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_payments_SavedStarGifts.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, stargift);
    }
}
