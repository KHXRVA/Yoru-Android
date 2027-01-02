// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_messages_AllStickers_allStickers extends TLGen_messages_AllStickers {
    public static final int constructor = 0xcdbbcebb;

    public long hash2;
    public ArrayList<TLRPC.StickerSet> sets = new ArrayList<>();

    @Override
    public String getName() {
        return "messages.allStickers";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        hash2 = stream.readInt64(exception);
        sets = Vector.deserialize(stream, TLRPC.StickerSet::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(hash2);
        Vector.serialize(stream, sets);
    }
}
