// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputWallPaper_inputWallPaperSlug extends TLGen_InputWallPaper {
    public static final int constructor = 0x72091c80;

    public String slug;

    @Override
    public String getName() {
        return "inputWallPaperSlug";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        slug = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(slug);
    }
}
