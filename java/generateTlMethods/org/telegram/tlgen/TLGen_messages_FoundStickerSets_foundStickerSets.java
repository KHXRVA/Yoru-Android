// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_messages_FoundStickerSets_foundStickerSets extends TLGen_messages_FoundStickerSets {
    public static final int constructor = 0x8af09dd2;

    public long hash;
    public ArrayList<TLGen_StickerSetCovered> sets = new ArrayList<>();

    @Override
    public String getName() {
        return "messages.foundStickerSets";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        hash = stream.readInt64(exception);
        sets = Vector.deserialize(stream, TLGen_StickerSetCovered::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(hash);
        Vector.serialize(stream, sets);
    }
}
