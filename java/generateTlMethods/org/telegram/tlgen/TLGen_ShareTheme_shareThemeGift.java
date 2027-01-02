// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.tl.TL_stars;

public final class TLGen_ShareTheme_shareThemeGift extends TLGen_ShareTheme {
    public static final int constructor = 0xebece66d;

    public TL_stars.StarGift stargift;

    @Override
    public String getName() {
        return "shareThemeGift";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        stargift = TL_stars.StarGift.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stargift.serializeToStream(stream);
    }
}
