// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_TopPeerCategoryPeers extends TLObject {
    public static final int constructor = 0xfb834291;

    public TLGen_TopPeerCategory category;
    public int count;
    public ArrayList<TLGen_TopPeer> peers = new ArrayList<>();

    public static TLGen_TopPeerCategoryPeers TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_TopPeerCategoryPeers result = TLGen_TopPeerCategoryPeers.constructor != constructor ? null : new TLGen_TopPeerCategoryPeers();
        return TLdeserialize("topPeerCategoryPeers", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "topPeerCategoryPeers";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        category = TLGen_TopPeerCategory.TLdeserialize(stream, stream.readInt32(exception), exception);
        count = stream.readInt32(exception);
        peers = Vector.deserialize(stream, TLGen_TopPeer::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        category.serializeToStream(stream);
        stream.writeInt32(count);
        Vector.serialize(stream, peers);
    }
}
