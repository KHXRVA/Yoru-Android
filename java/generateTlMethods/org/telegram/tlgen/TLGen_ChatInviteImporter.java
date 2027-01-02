// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_ChatInviteImporter extends TLObject {
    public static final int constructor = 0x8c5adfd9;

    private int flags;
    public boolean requested;
    public boolean via_chatlist;
    public long user_id;
    public int date;
    public String about;
    public long approved_by;

    public static TLGen_ChatInviteImporter TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_ChatInviteImporter result = TLGen_ChatInviteImporter.constructor != constructor ? null : new TLGen_ChatInviteImporter();
        return TLdeserialize("chatInviteImporter", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "chatInviteImporter";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        requested = hasFlag(flags, FLAG_0);
        via_chatlist = hasFlag(flags, FLAG_3);
        user_id = stream.readInt64(exception);
        date = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_2)) {
            about = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            approved_by = stream.readInt64(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, requested);
        flags = setFlag(flags, FLAG_3, via_chatlist);
        stream.writeInt32(flags);
        stream.writeInt64(user_id);
        stream.writeInt32(date);
        if (hasFlag(flags, FLAG_2)) {
            stream.writeString(about);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt64(approved_by);
        }
    }
}
