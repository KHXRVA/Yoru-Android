// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_DialogPeer_dialogPeerCommunity extends TLGen_DialogPeer {
    public static final int constructor = 0x2f65c8e4;

    public long community_id;

    @Override
    public String getName() {
        return "dialogPeerCommunity";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        community_id = stream.readInt64(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(community_id);
    }
}
