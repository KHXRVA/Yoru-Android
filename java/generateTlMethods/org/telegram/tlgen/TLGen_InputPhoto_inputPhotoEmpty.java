// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputPhoto_inputPhotoEmpty extends TLGen_InputPhoto {
    public static final int constructor = 0x1cd7bf0d;

    @Override
    public String getName() {
        return "inputPhotoEmpty";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
