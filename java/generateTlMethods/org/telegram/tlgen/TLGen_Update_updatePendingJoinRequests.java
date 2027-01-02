// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_Update_updatePendingJoinRequests extends TLGen_Update {
    public static final int constructor = 0x7063c3db;

    public TLGen_Peer peer;
    public int requests_pending;
    public ArrayList<Long> recent_requesters = new ArrayList<>();

    @Override
    public String getName() {
        return "updatePendingJoinRequests";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        peer = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        requests_pending = stream.readInt32(exception);
        recent_requesters = Vector.deserializeLong(stream, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        stream.writeInt32(requests_pending);
        Vector.serializeLong(stream, recent_requesters);
    }
}
