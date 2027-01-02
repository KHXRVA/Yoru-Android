// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_MessagesFilter_inputMessagesFilterRoundVoice extends TLGen_MessagesFilter {
    public static final int constructor = 0x7a7c17a4;

    @Override
    public String getName() {
        return "inputMessagesFilterRoundVoice";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
