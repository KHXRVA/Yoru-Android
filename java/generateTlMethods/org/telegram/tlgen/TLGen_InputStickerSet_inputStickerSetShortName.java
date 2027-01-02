// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputStickerSet_inputStickerSetShortName extends TLGen_InputStickerSet {
    public static final int constructor = 0x861cc8a0;

    @Override
    public String getName() {
        return "inputStickerSetShortName";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        short_name = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(short_name);
    }
}
