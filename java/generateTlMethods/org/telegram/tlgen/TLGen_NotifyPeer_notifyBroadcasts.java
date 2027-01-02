// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_NotifyPeer_notifyBroadcasts extends TLGen_NotifyPeer {
    public static final int constructor = 0xd612e8ef;

    @Override
    public String getName() {
        return "notifyBroadcasts";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
