// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_TopPeer extends TLObject {
    public static final int constructor = 0xedcdc05b;

    public TLGen_Peer peer;
    public double rating;

    public static TLGen_TopPeer TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_TopPeer result = TLGen_TopPeer.constructor != constructor ? null : new TLGen_TopPeer();
        return TLdeserialize("topPeer", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "topPeer";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        peer = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        rating = stream.readDouble(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        stream.writeDouble(rating);
    }
}
