// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

public class TLGen_WallPaper_wallPaper extends TLGen_WallPaper {
    public static final int constructor = 0xa437c3ed;

    @Override
    public String getName() {
        return "wallPaper";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        id = stream.readInt64(exception);
        flags = stream.readInt32(exception);
        creator = hasFlag(flags, FLAG_0);
        isDefault = hasFlag(flags, FLAG_1);
        pattern = hasFlag(flags, FLAG_3);
        dark = hasFlag(flags, FLAG_4);
        access_hash = stream.readInt64(exception);
        slug = stream.readString(exception);
        document = TLRPC.Document.TLdeserialize(stream, stream.readInt32(exception), exception);
        if (hasFlag(flags, FLAG_2)) {
            settings = TLGen_WallPaperSettings.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(id);
        flags = setFlag(flags, FLAG_0, creator);
        flags = setFlag(flags, FLAG_1, isDefault);
        flags = setFlag(flags, FLAG_3, pattern);
        flags = setFlag(flags, FLAG_4, dark);
        stream.writeInt32(flags);
        stream.writeInt64(access_hash);
        stream.writeString(slug);
        document.serializeToStream(stream);
        if (hasFlag(flags, FLAG_2)) {
            settings.serializeToStream(stream);
        }
    }
}
