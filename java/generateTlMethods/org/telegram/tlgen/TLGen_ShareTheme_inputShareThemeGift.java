// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_ShareTheme_inputShareThemeGift extends TLGen_ShareTheme {
    public static final int constructor = 0x3fb92b5b;

    public TLGen_InputSavedStarGift stargift;

    @Override
    public String getName() {
        return "inputShareThemeGift";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        stargift = TLGen_InputSavedStarGift.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stargift.serializeToStream(stream);
    }
}
