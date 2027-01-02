// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stars;

import java.util.ArrayList;

public final class TLGen_ChatTheme_chatThemeUniqueGift extends TLGen_ChatTheme {
    public static final int constructor = 0x3458f9c8;

    public TL_stars.StarGift gift;
    public ArrayList<TLGen_ThemeSettings> theme_settings = new ArrayList<>();

    @Override
    public String getName() {
        return "chatThemeUniqueGift";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        gift = TL_stars.StarGift.TLdeserialize(stream, stream.readInt32(exception), exception);
        theme_settings = Vector.deserialize(stream, TLGen_ThemeSettings::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        gift.serializeToStream(stream);
        Vector.serialize(stream, theme_settings);
    }
}
