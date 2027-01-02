// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;

final class TLGen_WallPaperSettings_wallPaperSettings_layer167 extends TLGen_WallPaperSettings_wallPaperSettings {
    public static final int constructor = 0x1dc1bca4;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        flags &= ~FLAG_7;
        blur = hasFlag(flags, FLAG_1);
        motion = hasFlag(flags, FLAG_2);
        if (hasFlag(flags, FLAG_0)) {
            background_color = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_4)) {
            second_background_color = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_5)) {
            third_background_color = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_6)) {
            fourth_background_color = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_3)) {
            intensity = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_4)) {
            rotation = stream.readInt32(exception);
        }
    }
}
