// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_messages_ChatInviteImporters extends TLObject {
    public static final int constructor = 0x81b6b00a;

    public int count;
    public ArrayList<TLGen_ChatInviteImporter> importers = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();

    public static TLGen_messages_ChatInviteImporters TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_messages_ChatInviteImporters result = TLGen_messages_ChatInviteImporters.constructor != constructor ? null : new TLGen_messages_ChatInviteImporters();
        return TLdeserialize("messages.chatInviteImporters", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "messages.chatInviteImporters";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        count = stream.readInt32(exception);
        importers = Vector.deserialize(stream, TLGen_ChatInviteImporter::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(count);
        Vector.serialize(stream, importers);
        Vector.serialize(stream, users);
    }
}
