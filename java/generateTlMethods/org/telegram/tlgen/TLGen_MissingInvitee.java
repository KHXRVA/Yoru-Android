// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_MissingInvitee extends TLObject {
    public static final int constructor = 0x628c9224;

    private int flags;
    public boolean premium_would_allow_invite;
    public boolean premium_required_for_pm;
    public long user_id;

    public static TLGen_MissingInvitee TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_MissingInvitee result = TLGen_MissingInvitee.constructor != constructor ? null : new TLGen_MissingInvitee();
        return TLdeserialize("missingInvitee", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "missingInvitee";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        premium_would_allow_invite = hasFlag(flags, FLAG_0);
        premium_required_for_pm = hasFlag(flags, FLAG_1);
        user_id = stream.readInt64(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, premium_would_allow_invite);
        flags = setFlag(flags, FLAG_1, premium_required_for_pm);
        stream.writeInt32(flags);
        stream.writeInt64(user_id);
    }
}
