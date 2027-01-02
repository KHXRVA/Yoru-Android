// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_Update_updatePeerLocated extends TLGen_Update {
    public static final int constructor = 0xb4afcfb0;

    public ArrayList<TLGen_PeerLocated> peers = new ArrayList<>();

    @Override
    public String getName() {
        return "updatePeerLocated";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        peers = Vector.deserialize(stream, TLGen_PeerLocated::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, peers);
    }
}
