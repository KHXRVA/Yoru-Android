// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updatePeerSettings extends TLGen_Update {
    public static final int constructor = 0x6a7e7366;

    public TLGen_Peer peer;
    public TLGen_PeerSettings settings;

    @Override
    public String getName() {
        return "updatePeerSettings";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        peer = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        settings = TLGen_PeerSettings.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        settings.serializeToStream(stream);
    }
}
