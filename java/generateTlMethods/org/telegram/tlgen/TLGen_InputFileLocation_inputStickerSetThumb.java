// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputFileLocation_inputStickerSetThumb extends TLGen_InputFileLocation {
    public static final int constructor = 0x9d84f3db;

    public TLGen_InputStickerSet stickerset;
    public int thumb_version;

    @Override
    public String getName() {
        return "inputStickerSetThumb";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        stickerset = TLGen_InputStickerSet.TLdeserialize(stream, stream.readInt32(exception), exception);
        thumb_version = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stickerset.serializeToStream(stream);
        stream.writeInt32(thumb_version);
    }
}
