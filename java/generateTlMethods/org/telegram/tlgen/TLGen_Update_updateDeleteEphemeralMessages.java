// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_Update_updateDeleteEphemeralMessages extends TLGen_Update {
    public static final int constructor = 0x56dbfcf8;

    public TLGen_Peer peer;
    public ArrayList<Integer> ids = new ArrayList<>();

    @Override
    public String getName() {
        return "updateDeleteEphemeralMessages";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        peer = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        ids = Vector.deserializeInt(stream, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        Vector.serializeInt(stream, ids);
    }
}
