// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.Vector;

final class TLGen_ThemeSettings_themeSettings_layer132 extends TLGen_ThemeSettings_themeSettings {
    public static final int constructor = 0x8db4e76c;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        flags &= ~FLAG_3;
        message_colors_animated = hasFlag(flags, FLAG_2);
        base_theme = TLGen_BaseTheme.TLdeserialize(stream, stream.readInt32(exception), exception);
        accent_color = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_0)) {
            message_colors = Vector.deserializeInt(stream, exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            wallpaper = TLGen_WallPaper.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }
}
