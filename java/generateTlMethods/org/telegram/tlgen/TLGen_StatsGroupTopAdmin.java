// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_StatsGroupTopAdmin extends TLObject {
    public static final int constructor = 0xd7584c87;

    public long user_id;
    public int deleted;
    public int kicked;
    public int banned;

    public static TLGen_StatsGroupTopAdmin TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_StatsGroupTopAdmin result = TLGen_StatsGroupTopAdmin.constructor != constructor ? null : new TLGen_StatsGroupTopAdmin();
        return TLdeserialize("statsGroupTopAdmin", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "statsGroupTopAdmin";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        user_id = stream.readInt64(exception);
        deleted = stream.readInt32(exception);
        kicked = stream.readInt32(exception);
        banned = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(user_id);
        stream.writeInt32(deleted);
        stream.writeInt32(kicked);
        stream.writeInt32(banned);
    }
}
