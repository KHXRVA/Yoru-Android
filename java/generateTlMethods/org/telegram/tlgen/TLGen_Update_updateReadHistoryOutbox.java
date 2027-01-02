// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateReadHistoryOutbox extends TLGen_Update {
    public static final int constructor = 0x2f2f21bf;

    public TLGen_Peer peer;
    public int max_id;
    public int pts;
    public int pts_count;

    @Override
    public String getName() {
        return "updateReadHistoryOutbox";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        peer = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        max_id = stream.readInt32(exception);
        pts = stream.readInt32(exception);
        pts_count = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        stream.writeInt32(max_id);
        stream.writeInt32(pts);
        stream.writeInt32(pts_count);
    }
}
