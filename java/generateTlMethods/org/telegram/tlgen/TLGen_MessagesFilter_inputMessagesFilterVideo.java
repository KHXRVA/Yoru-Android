// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_MessagesFilter_inputMessagesFilterVideo extends TLGen_MessagesFilter {
    public static final int constructor = 0x9fc00e65;

    @Override
    public String getName() {
        return "inputMessagesFilterVideo";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
