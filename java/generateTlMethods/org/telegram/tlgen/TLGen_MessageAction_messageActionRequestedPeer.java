// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public class TLGen_MessageAction_messageActionRequestedPeer extends TLGen_MessageAction {
    public static final int constructor = 0x31518e9b;

    public int button_id;
    public ArrayList<TLGen_Peer> peers = new ArrayList<>();

    @Override
    public String getName() {
        return "messageActionRequestedPeer";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        button_id = stream.readInt32(exception);
        peers = Vector.deserialize(stream, TLGen_Peer::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(button_id);
        Vector.serialize(stream, peers);
    }
}
