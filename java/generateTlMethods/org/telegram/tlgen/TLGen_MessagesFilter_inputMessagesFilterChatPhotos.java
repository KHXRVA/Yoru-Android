// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public class TLGen_MessagesFilter_inputMessagesFilterChatPhotos extends TLGen_MessagesFilter {
    public static final int constructor = 0x3a20ecb8;

    @Override
    public String getName() {
        return "inputMessagesFilterChatPhotos";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
