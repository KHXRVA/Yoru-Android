// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_NotifyPeer_notifyChats extends TLGen_NotifyPeer {
    public static final int constructor = 0xc007cec3;

    @Override
    public String getName() {
        return "notifyChats";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
