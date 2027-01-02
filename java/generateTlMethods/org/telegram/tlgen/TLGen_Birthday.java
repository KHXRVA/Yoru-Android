// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_Birthday extends TLObject {
    public static final int constructor = 0x6c8e1e06;

    public int flags;
    public int day;
    public int month;
    public int year;

    public static TLGen_Birthday TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_Birthday result = TLGen_Birthday.constructor != constructor ? null : new TLGen_Birthday();
        return TLdeserialize("birthday", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "birthday";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        day = stream.readInt32(exception);
        month = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_0)) {
            year = stream.readInt32(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        stream.writeInt32(day);
        stream.writeInt32(month);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt32(year);
        }
    }
}
