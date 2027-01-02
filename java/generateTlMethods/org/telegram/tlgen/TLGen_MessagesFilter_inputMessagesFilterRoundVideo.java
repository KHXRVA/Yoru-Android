// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_MessagesFilter_inputMessagesFilterRoundVideo extends TLGen_MessagesFilter {
    public static final int constructor = 0xb549da53;

    @Override
    public String getName() {
        return "inputMessagesFilterRoundVideo";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
