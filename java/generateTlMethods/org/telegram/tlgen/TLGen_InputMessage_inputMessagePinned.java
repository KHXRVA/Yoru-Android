// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputMessage_inputMessagePinned extends TLGen_InputMessage {
    public static final int constructor = 0x86872538;

    @Override
    public String getName() {
        return "inputMessagePinned";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
