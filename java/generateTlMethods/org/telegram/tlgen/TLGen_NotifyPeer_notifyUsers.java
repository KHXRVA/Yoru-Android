// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_NotifyPeer_notifyUsers extends TLGen_NotifyPeer {
    public static final int constructor = 0xb4c83b4c;

    @Override
    public String getName() {
        return "notifyUsers";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
