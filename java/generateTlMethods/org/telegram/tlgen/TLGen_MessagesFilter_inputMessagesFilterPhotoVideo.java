// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_MessagesFilter_inputMessagesFilterPhotoVideo extends TLGen_MessagesFilter {
    public static final int constructor = 0x56e9f0e4;

    @Override
    public String getName() {
        return "inputMessagesFilterPhotoVideo";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
