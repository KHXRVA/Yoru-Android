// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public class TLGen_WallPaperSettings_wallPaperSettings extends TLGen_WallPaperSettings {
    public static final int constructor = 0x372efcd0;

    @Override
    public String getName() {
        return "wallPaperSettings";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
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
        if (hasFlag(flags, FLAG_7)) {
            emoticon = stream.readString(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, blur);
        flags = setFlag(flags, FLAG_2, motion);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt32(background_color);
        }
        if (hasFlag(flags, FLAG_4)) {
            stream.writeInt32(second_background_color);
        }
        if (hasFlag(flags, FLAG_5)) {
            stream.writeInt32(third_background_color);
        }
        if (hasFlag(flags, FLAG_6)) {
            stream.writeInt32(fourth_background_color);
        }
        if (hasFlag(flags, FLAG_3)) {
            stream.writeInt32(intensity);
        }
        if (hasFlag(flags, FLAG_4)) {
            stream.writeInt32(rotation);
        }
        if (hasFlag(flags, FLAG_7)) {
            stream.writeString(emoticon);
        }
    }
}
