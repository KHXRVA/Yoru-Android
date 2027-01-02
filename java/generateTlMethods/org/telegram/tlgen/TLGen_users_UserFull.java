// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_users_UserFull extends TLObject {
    public static final int constructor = 0x3b6d152e;

    public TLGen_UserFull full_user;
    public ArrayList<TLGen_Chat> chats = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();

    public static TLGen_users_UserFull TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_users_UserFull result = TLGen_users_UserFull.constructor != constructor ? null : new TLGen_users_UserFull();
        return TLdeserialize("users.userFull", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "users.userFull";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        full_user = TLGen_UserFull.TLdeserialize(stream, stream.readInt32(exception), exception);
        chats = Vector.deserialize(stream, TLGen_Chat::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        full_user.serializeToStream(stream);
        Vector.serialize(stream, chats);
        Vector.serialize(stream, users);
    }
}
