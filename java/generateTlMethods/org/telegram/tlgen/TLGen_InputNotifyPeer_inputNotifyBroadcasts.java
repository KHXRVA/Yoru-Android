// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputNotifyPeer_inputNotifyBroadcasts extends TLGen_InputNotifyPeer {
    public static final int constructor = 0xb1db7c7e;

    @Override
    public String getName() {
        return "inputNotifyBroadcasts";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
