// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;

final class TLGen_WallPaperSettings_wallPaperSettings_layer106 extends TLGen_WallPaperSettings_wallPaperSettings {
    public static final int constructor = 0xa12f40b8;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        flags &= ~(FLAG_4 | FLAG_5 | FLAG_6 | FLAG_7);
        blur = hasFlag(flags, FLAG_1);
        motion = hasFlag(flags, FLAG_2);
        if (hasFlag(flags, FLAG_0)) {
            background_color = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_3)) {
            intensity = stream.readInt32(exception);
        }
    }
}
