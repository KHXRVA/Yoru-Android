// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_InputThemeSettings extends TLObject {
    public static final int constructor = 0x8fde504f;

    public int flags;
    public boolean message_colors_animated;
    public TLGen_BaseTheme base_theme;
    public int accent_color;
    public int outbox_accent_color;
    public ArrayList<Integer> message_colors = new ArrayList<>();
    public TLGen_InputWallPaper wallpaper;
    public TLGen_WallPaperSettings wallpaper_settings;

    public static TLGen_InputThemeSettings TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_InputThemeSettings result = TLGen_InputThemeSettings.constructor != constructor ? null : new TLGen_InputThemeSettings();
        return TLdeserialize("inputThemeSettings", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "inputThemeSettings";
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
            wallpaper = TLGen_InputWallPaper.TLdeserialize(stream, stream.readInt32(exception), exception);
            wallpaper_settings = TLGen_WallPaperSettings.TLdeserialize(stream, stream.readInt32(exception), exception);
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
            wallpaper_settings.serializeToStream(stream);
        }
    }
}
