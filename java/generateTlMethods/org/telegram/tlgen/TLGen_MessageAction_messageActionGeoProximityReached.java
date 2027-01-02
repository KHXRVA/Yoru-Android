// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_MessageAction_messageActionGeoProximityReached extends TLGen_MessageAction {
    public static final int constructor = 0x98e0d697;

    public TLGen_Peer from_id;
    public TLGen_Peer to_id;
    public int distance;

    @Override
    public String getName() {
        return "messageActionGeoProximityReached";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        from_id = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        to_id = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        distance = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        from_id.serializeToStream(stream);
        to_id.serializeToStream(stream);
        stream.writeInt32(distance);
    }
}
