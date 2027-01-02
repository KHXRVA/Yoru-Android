// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_MessagesFilter_inputMessagesFilterEmpty extends TLGen_MessagesFilter {
    public static final int constructor = 0x57e2f66c;

    @Override
    public String getName() {
        return "inputMessagesFilterEmpty";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
