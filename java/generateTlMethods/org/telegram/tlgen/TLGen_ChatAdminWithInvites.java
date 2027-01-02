// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_ChatAdminWithInvites extends TLObject {
    public static final int constructor = 0xf2ecef23;

    public long admin_id;
    public int invites_count;
    public int revoked_invites_count;

    public static TLGen_ChatAdminWithInvites TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_ChatAdminWithInvites result = TLGen_ChatAdminWithInvites.constructor != constructor ? null : new TLGen_ChatAdminWithInvites();
        return TLdeserialize("chatAdminWithInvites", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "chatAdminWithInvites";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        admin_id = stream.readInt64(exception);
        invites_count = stream.readInt32(exception);
        revoked_invites_count = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(admin_id);
        stream.writeInt32(invites_count);
        stream.writeInt32(revoked_invites_count);
    }
}
