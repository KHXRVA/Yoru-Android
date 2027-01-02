// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

public class TLGen_ThemeSettings_themeSettings extends TLGen_ThemeSettings {
    public static final int constructor = 0xfa58b6d4;

    @Override
    public String getName() {
        return "themeSettings";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        message_colors_animated = hasFlag(flags, FLAG_2);
        base_theme = TLGen_BaseTheme.TLdeserialize(stream, stream.readInt32(exception), exception);
        accent_color = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_3)) {
            outbox_accent_color = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_0)) {
            message_colors = Vector.deserializeInt(stream, exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            wallpaper = TLGen_WallPaper.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_2, message_colors_animated);
        stream.writeInt32(flags);
        base_theme.serializeToStream(stream);
        stream.writeInt32(accent_color);
        if (hasFlag(flags, FLAG_3)) {
            stream.writeInt32(outbox_accent_color);
        }
        if (hasFlag(flags, FLAG_0)) {
            Vector.serializeInt(stream, message_colors);
        }
        if (hasFlag(flags, FLAG_1)) {
            wallpaper.serializeToStream(stream);
        }
    }
}
