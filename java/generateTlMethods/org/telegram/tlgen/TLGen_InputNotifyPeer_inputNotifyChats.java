// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputNotifyPeer_inputNotifyChats extends TLGen_InputNotifyPeer {
    public static final int constructor = 0x4a95e84e;

    @Override
    public String getName() {
        return "inputNotifyChats";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
