// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_StatsGroupTopInviter extends TLObject {
    public static final int constructor = 0x535f779d;

    public long user_id;
    public int invitations;

    public static TLGen_StatsGroupTopInviter TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_StatsGroupTopInviter result = TLGen_StatsGroupTopInviter.constructor != constructor ? null : new TLGen_StatsGroupTopInviter();
        return TLdeserialize("statsGroupTopInviter", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "statsGroupTopInviter";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        user_id = stream.readInt64(exception);
        invitations = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(user_id);
        stream.writeInt32(invitations);
    }
}
