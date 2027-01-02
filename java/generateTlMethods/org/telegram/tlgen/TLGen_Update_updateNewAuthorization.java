// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateNewAuthorization extends TLGen_Update {
    public static final int constructor = 0x8951abef;

    private int flags;
    public boolean unconfirmed;
    public long hash;
    public int date;
    public String device;
    public String location;

    @Override
    public String getName() {
        return "updateNewAuthorization";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        unconfirmed = hasFlag(flags, FLAG_0);
        hash = stream.readInt64(exception);
        if (hasFlag(flags, FLAG_0)) {
            date = stream.readInt32(exception);
            device = stream.readString(exception);
            location = stream.readString(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        stream.writeInt64(hash);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt32(date);
            stream.writeString(device);
            stream.writeString(location);
        }
    }
}
