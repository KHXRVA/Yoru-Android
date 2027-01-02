// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_messages_ExportedChatInvites extends TLObject {
    public static final int constructor = 0xbdc62dcc;

    public int count;
    public ArrayList<TLGen_ExportedChatInvite> invites = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();

    public static TLGen_messages_ExportedChatInvites TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_messages_ExportedChatInvites result = TLGen_messages_ExportedChatInvites.constructor != constructor ? null : new TLGen_messages_ExportedChatInvites();
        return TLdeserialize("messages.exportedChatInvites", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "messages.exportedChatInvites";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        count = stream.readInt32(exception);
        invites = Vector.deserialize(stream, TLGen_ExportedChatInvite::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(count);
        Vector.serialize(stream, invites);
        Vector.serialize(stream, users);
    }
}
