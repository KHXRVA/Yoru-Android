// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public class TLGen_StickerSetCovered_stickerSetFullCovered extends TLGen_StickerSetCovered {
    public static final int constructor = 0x40d13c0e;

    public ArrayList<TLGen_StickerPack> packs = new ArrayList<>();
    public ArrayList<TLGen_StickerKeyword> keywords = new ArrayList<>();
    public ArrayList<TLRPC.Document> documents = new ArrayList<>();

    @Override
    public String getName() {
        return "stickerSetFullCovered";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        set = TLRPC.StickerSet.TLdeserialize(stream, stream.readInt32(exception), exception);
        packs = Vector.deserialize(stream, TLGen_StickerPack::TLdeserialize, exception);
        keywords = Vector.deserialize(stream, TLGen_StickerKeyword::TLdeserialize, exception);
        documents = Vector.deserialize(stream, TLRPC.Document::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        set.serializeToStream(stream);
        Vector.serialize(stream, packs);
        Vector.serialize(stream, keywords);
        Vector.serialize(stream, documents);
    }
}
