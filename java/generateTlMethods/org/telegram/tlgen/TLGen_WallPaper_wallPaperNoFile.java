// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public class TLGen_WallPaper_wallPaperNoFile extends TLGen_WallPaper {
    public static final int constructor = 0xe0804116;

    @Override
    public String getName() {
        return "wallPaperNoFile";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        id = stream.readInt64(exception);
        flags = stream.readInt32(exception);
        isDefault = hasFlag(flags, FLAG_1);
        dark = hasFlag(flags, FLAG_4);
        if (hasFlag(flags, FLAG_2)) {
            settings = TLGen_WallPaperSettings.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(id);
        flags = setFlag(flags, FLAG_1, isDefault);
        flags = setFlag(flags, FLAG_4, dark);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_2)) {
            settings.serializeToStream(stream);
        }
    }
}
