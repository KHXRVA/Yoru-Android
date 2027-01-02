// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

public final class TLGen_contacts_Blocked_blockedSlice extends TLGen_contacts_Blocked {
    public static final int constructor = 0xe1664194;

    @Override
    public String getName() {
        return "contacts.blockedSlice";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        count = stream.readInt32(exception);
        blocked = Vector.deserialize(stream, TLGen_PeerBlocked::TLdeserialize, exception);
        chats = Vector.deserialize(stream, TLGen_Chat::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(count);
        Vector.serialize(stream, blocked);
        Vector.serialize(stream, chats);
        Vector.serialize(stream, users);
    }
}
