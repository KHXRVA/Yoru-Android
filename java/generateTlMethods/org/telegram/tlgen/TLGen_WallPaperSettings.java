// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_WallPaperSettings extends TLObject {
    public int flags;
    public boolean blur;
    public boolean motion;
    public int background_color;
    public int second_background_color;
    public int third_background_color;
    public int fourth_background_color;
    public int intensity;
    public int rotation;
    public String emoticon;

    public static TLGen_WallPaperSettings TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("WallPaperSettings", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_WallPaperSettings fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_WallPaperSettings_wallPaperSettings.constructor:
                return new TLGen_WallPaperSettings_wallPaperSettings();
            case TLGen_WallPaperSettings_wallPaperSettings_layer167.constructor:
                return new TLGen_WallPaperSettings_wallPaperSettings_layer167();
            case TLGen_WallPaperSettings_wallPaperSettings_layer128.constructor:
                return new TLGen_WallPaperSettings_wallPaperSettings_layer128();
            case TLGen_WallPaperSettings_wallPaperSettings_layer106.constructor:
                return new TLGen_WallPaperSettings_wallPaperSettings_layer106();
        }
        return null;
    }
}
