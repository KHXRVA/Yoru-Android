// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

import java.util.ArrayList;

public abstract class TLGen_ThemeSettings extends TLObject {
    public int flags;
    public boolean message_colors_animated;
    public TLGen_BaseTheme base_theme;
    public int accent_color;
    public int outbox_accent_color;
    public ArrayList<Integer> message_colors = new ArrayList<>();
    public TLGen_WallPaper wallpaper;

    public static TLGen_ThemeSettings TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("ThemeSettings", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_ThemeSettings fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_ThemeSettings_themeSettings.constructor:
                return new TLGen_ThemeSettings_themeSettings();
            case TLGen_ThemeSettings_themeSettings_layer132.constructor:
                return new TLGen_ThemeSettings_themeSettings_layer132();
            case TLRPC.TL_themeSettings_layer131.constructor:
                return new TLRPC.TL_themeSettings_layer131();
        }
        return null;
    }
}
