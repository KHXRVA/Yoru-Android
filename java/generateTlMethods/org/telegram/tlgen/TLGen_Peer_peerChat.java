// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public class TLGen_Peer_peerChat extends TLGen_Peer {
    public static final int constructor = 0x36c6019a;

    @Override
    public String getName() {
        return "peerChat";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        chat_id = stream.readInt64(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(chat_id);
    }
}
