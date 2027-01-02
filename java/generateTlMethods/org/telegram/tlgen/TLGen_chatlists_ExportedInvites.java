// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_chatlists;

import java.util.ArrayList;

public final class TLGen_chatlists_ExportedInvites extends TLObject {
    public static final int constructor = 0x10ab6dc7;

    public ArrayList<TL_chatlists.TL_exportedChatlistInvite> invites = new ArrayList<>();
    public ArrayList<TLGen_Chat> chats = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();

    public static TLGen_chatlists_ExportedInvites TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_chatlists_ExportedInvites result = TLGen_chatlists_ExportedInvites.constructor != constructor ? null : new TLGen_chatlists_ExportedInvites();
        return TLdeserialize("chatlists.exportedInvites", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "chatlists.exportedInvites";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        invites = Vector.deserialize(stream, TL_chatlists.TL_exportedChatlistInvite::TLdeserialize, exception);
        chats = Vector.deserialize(stream, TLGen_Chat::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, invites);
        Vector.serialize(stream, chats);
        Vector.serialize(stream, users);
    }
}
