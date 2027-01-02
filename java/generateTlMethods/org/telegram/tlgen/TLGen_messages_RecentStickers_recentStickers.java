// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_messages_RecentStickers_recentStickers extends TLGen_messages_RecentStickers {
    public static final int constructor = 0x88d37c56;

    public long hash;
    public ArrayList<TLGen_StickerPack> packs = new ArrayList<>();
    public ArrayList<TLRPC.Document> stickers = new ArrayList<>();
    public ArrayList<Integer> dates = new ArrayList<>();

    @Override
    public String getName() {
        return "messages.recentStickers";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        hash = stream.readInt64(exception);
        packs = Vector.deserialize(stream, TLGen_StickerPack::TLdeserialize, exception);
        stickers = Vector.deserialize(stream, TLRPC.Document::TLdeserialize, exception);
        dates = Vector.deserializeInt(stream, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(hash);
        Vector.serialize(stream, packs);
        Vector.serialize(stream, stickers);
        Vector.serializeInt(stream, dates);
    }
}
