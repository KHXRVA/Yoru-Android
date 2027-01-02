// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_payments_updateStarGiftCollection extends TLMethod<TLGen_StarGiftCollection> {
    public static final int constructor = 0x4fddbee7;

    public int flags;
    public TLGen_InputPeer peer;
    public int collection_id;
    public String title;
    public ArrayList<TLGen_InputSavedStarGift> delete_stargift = new ArrayList<>();
    public ArrayList<TLGen_InputSavedStarGift> add_stargift = new ArrayList<>();
    public ArrayList<TLGen_InputSavedStarGift> order = new ArrayList<>();

    @Override
    public String getName() {
        return "payments.updateStarGiftCollection";
    }

    @Override
    public TLGen_StarGiftCollection deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_StarGiftCollection.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, title != null);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        stream.writeInt32(collection_id);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(title);
        }
        if (hasFlag(flags, FLAG_1)) {
            Vector.serialize(stream, delete_stargift);
        }
        if (hasFlag(flags, FLAG_2)) {
            Vector.serialize(stream, add_stargift);
        }
        if (hasFlag(flags, FLAG_3)) {
            Vector.serialize(stream, order);
        }
    }
}
