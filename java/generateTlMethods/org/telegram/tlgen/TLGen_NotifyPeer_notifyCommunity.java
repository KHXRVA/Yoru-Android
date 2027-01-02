// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_NotifyPeer_notifyCommunity extends TLGen_NotifyPeer {
    public static final int constructor = 0xbe376999;

    public long community_id;

    @Override
    public String getName() {
        return "notifyCommunity";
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
