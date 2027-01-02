// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_MessagesFilter_inputMessagesFilterPinned extends TLGen_MessagesFilter {
    public static final int constructor = 0x1bb00451;

    @Override
    public String getName() {
        return "inputMessagesFilterPinned";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
