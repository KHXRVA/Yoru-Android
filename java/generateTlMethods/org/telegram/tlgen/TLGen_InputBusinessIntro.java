// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_InputBusinessIntro extends TLObject {
    public static final int constructor = 0x9c469cd;

    public int flags;
    public String title;
    public String description;
    public TLGen_InputDocument sticker;

    public static TLGen_InputBusinessIntro TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_InputBusinessIntro result = TLGen_InputBusinessIntro.constructor != constructor ? null : new TLGen_InputBusinessIntro();
        return TLdeserialize("inputBusinessIntro", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "inputBusinessIntro";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        title = stream.readString(exception);
        description = stream.readString(exception);
        if (hasFlag(flags, FLAG_0)) {
            sticker = TLGen_InputDocument.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        stream.writeString(title);
        stream.writeString(description);
        if (hasFlag(flags, FLAG_0)) {
            sticker.serializeToStream(stream);
        }
    }
}
