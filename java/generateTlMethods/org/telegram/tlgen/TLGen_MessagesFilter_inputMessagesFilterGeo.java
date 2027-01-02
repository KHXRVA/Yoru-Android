// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_MessagesFilter_inputMessagesFilterGeo extends TLGen_MessagesFilter {
    public static final int constructor = 0xe7026d0d;

    @Override
    public String getName() {
        return "inputMessagesFilterGeo";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
