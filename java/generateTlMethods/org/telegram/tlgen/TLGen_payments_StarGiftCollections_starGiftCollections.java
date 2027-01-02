// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_payments_StarGiftCollections_starGiftCollections extends TLGen_payments_StarGiftCollections {
    public static final int constructor = 0x8a2932f3;

    public ArrayList<TLGen_StarGiftCollection> collections = new ArrayList<>();

    @Override
    public String getName() {
        return "payments.starGiftCollections";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        collections = Vector.deserialize(stream, TLGen_StarGiftCollection::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, collections);
    }
}
