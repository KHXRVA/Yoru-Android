// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

public final class TLGen_BusinessIntro extends TLObject {
    public static final int constructor = 0x5a0a066d;

    public int flags;
    public String title;
    public String description;
    public TLRPC.Document sticker;

    public static TLGen_BusinessIntro TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_BusinessIntro result = TLGen_BusinessIntro.constructor != constructor ? null : new TLGen_BusinessIntro();
        return TLdeserialize("businessIntro", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "businessIntro";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        title = stream.readString(exception);
        description = stream.readString(exception);
        if (hasFlag(flags, FLAG_0)) {
            sticker = TLRPC.Document.TLdeserialize(stream, stream.readInt32(exception), exception);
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
