// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_MessagesFilter_inputMessagesFilterPhotos extends TLGen_MessagesFilter {
    public static final int constructor = 0x9609a51c;

    @Override
    public String getName() {
        return "inputMessagesFilterPhotos";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
