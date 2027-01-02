// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_payments_createStarGiftCollection extends TLMethod<TLGen_StarGiftCollection> {
    public static final int constructor = 0x1f4a0e87;

    public TLGen_InputPeer peer;
    public String title;
    public ArrayList<TLGen_InputSavedStarGift> stargift = new ArrayList<>();

    @Override
    public String getName() {
        return "payments.createStarGiftCollection";
    }

    @Override
    public TLGen_StarGiftCollection deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_StarGiftCollection.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        stream.writeString(title);
        Vector.serialize(stream, stargift);
    }
}
