// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_StickerPack extends TLObject {
    public static final int constructor = 0x12b299d4;

    public String emoticon;
    public ArrayList<Long> documents = new ArrayList<>();

    public static TLGen_StickerPack TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_StickerPack result = TLGen_StickerPack.constructor != constructor ? null : new TLGen_StickerPack();
        return TLdeserialize("stickerPack", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "stickerPack";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        emoticon = stream.readString(exception);
        documents = Vector.deserializeLong(stream, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(emoticon);
        Vector.serializeLong(stream, documents);
    }
}
