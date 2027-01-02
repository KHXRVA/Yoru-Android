// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_messages_ArchivedStickers extends TLObject {
    public static final int constructor = 0x4fcba9c8;

    public int count;
    public ArrayList<TLGen_StickerSetCovered> sets = new ArrayList<>();

    public static TLGen_messages_ArchivedStickers TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_messages_ArchivedStickers result = TLGen_messages_ArchivedStickers.constructor != constructor ? null : new TLGen_messages_ArchivedStickers();
        return TLdeserialize("messages.archivedStickers", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "messages.archivedStickers";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        count = stream.readInt32(exception);
        sets = Vector.deserialize(stream, TLGen_StickerSetCovered::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(count);
        Vector.serialize(stream, sets);
    }
}
