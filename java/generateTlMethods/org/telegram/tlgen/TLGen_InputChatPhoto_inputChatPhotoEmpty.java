// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputChatPhoto_inputChatPhotoEmpty extends TLGen_InputChatPhoto {
    public static final int constructor = 0x1ca48f57;

    @Override
    public String getName() {
        return "inputChatPhotoEmpty";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
