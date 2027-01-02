// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_MessagesFilter_inputMessagesFilterVoice extends TLGen_MessagesFilter {
    public static final int constructor = 0x50f5c392;

    @Override
    public String getName() {
        return "inputMessagesFilterVoice";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
