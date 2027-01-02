// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_messages_ChatAdminsWithInvites extends TLObject {
    public static final int constructor = 0xb69b72d7;

    public ArrayList<TLGen_ChatAdminWithInvites> admins = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();

    public static TLGen_messages_ChatAdminsWithInvites TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_messages_ChatAdminsWithInvites result = TLGen_messages_ChatAdminsWithInvites.constructor != constructor ? null : new TLGen_messages_ChatAdminsWithInvites();
        return TLdeserialize("messages.chatAdminsWithInvites", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "messages.chatAdminsWithInvites";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        admins = Vector.deserialize(stream, TLGen_ChatAdminWithInvites::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, admins);
        Vector.serialize(stream, users);
    }
}
