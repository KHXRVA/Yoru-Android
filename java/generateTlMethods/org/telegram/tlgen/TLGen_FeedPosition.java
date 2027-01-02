// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_FeedPosition extends TLObject {
    public static final int constructor = 0x5059dc73;

    public int date;
    public TLGen_Peer peer;
    public int id;

    public static TLGen_FeedPosition TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_FeedPosition result = TLGen_FeedPosition.constructor != constructor ? null : new TLGen_FeedPosition();
        return TLdeserialize("feedPosition", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "feedPosition";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        date = stream.readInt32(exception);
        peer = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        id = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(date);
        peer.serializeToStream(stream);
        stream.writeInt32(id);
    }
}
