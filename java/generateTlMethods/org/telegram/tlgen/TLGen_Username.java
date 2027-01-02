// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_Username extends TLObject {
    public static final int constructor = 0xb4073647;

    private int flags;
    public boolean editable;
    public boolean active;
    public boolean deletable;
    public boolean expired;
    public String username;

    public static TLGen_Username TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_Username result = TLGen_Username.constructor != constructor ? null : new TLGen_Username();
        return TLdeserialize("username", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "username";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        editable = hasFlag(flags, FLAG_0);
        active = hasFlag(flags, FLAG_1);
        deletable = hasFlag(flags, FLAG_2);
        expired = hasFlag(flags, FLAG_3);
        username = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, editable);
        flags = setFlag(flags, FLAG_1, active);
        flags = setFlag(flags, FLAG_2, deletable);
        flags = setFlag(flags, FLAG_3, expired);
        stream.writeInt32(flags);
        stream.writeString(username);
    }
}
