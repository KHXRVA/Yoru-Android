// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_messages_InvitedUsers extends TLObject {
    public static final int constructor = 0x7f5defa6;

    public TLGen_Updates updates;
    public ArrayList<TLGen_MissingInvitee> missing_invitees = new ArrayList<>();

    public static TLGen_messages_InvitedUsers TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_messages_InvitedUsers result = TLGen_messages_InvitedUsers.constructor != constructor ? null : new TLGen_messages_InvitedUsers();
        return TLdeserialize("messages.invitedUsers", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "messages.invitedUsers";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        updates = TLGen_Updates.TLdeserialize(stream, stream.readInt32(exception), exception);
        missing_invitees = Vector.deserialize(stream, TLGen_MissingInvitee::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        updates.serializeToStream(stream);
        Vector.serialize(stream, missing_invitees);
    }
}
