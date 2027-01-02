// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public class TLGen_InputPeer_inputPeerChannel extends TLGen_InputPeer {
    public static final int constructor = 0x27bcbbfc;

    @Override
    public String getName() {
        return "inputPeerChannel";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        channel_id = stream.readInt64(exception);
        access_hash = stream.readInt64(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(channel_id);
        stream.writeInt64(access_hash);
    }
}
