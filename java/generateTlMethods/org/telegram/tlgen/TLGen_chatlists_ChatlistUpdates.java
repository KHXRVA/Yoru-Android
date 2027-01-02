// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_chatlists_ChatlistUpdates extends TLObject {
    public static final int constructor = 0x93bd878d;

    public ArrayList<TLGen_Peer> missing_peers = new ArrayList<>();
    public ArrayList<TLGen_Chat> chats = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();

    public static TLGen_chatlists_ChatlistUpdates TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_chatlists_ChatlistUpdates result = TLGen_chatlists_ChatlistUpdates.constructor != constructor ? null : new TLGen_chatlists_ChatlistUpdates();
        return TLdeserialize("chatlists.chatlistUpdates", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "chatlists.chatlistUpdates";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        missing_peers = Vector.deserialize(stream, TLGen_Peer::TLdeserialize, exception);
        chats = Vector.deserialize(stream, TLGen_Chat::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, missing_peers);
        Vector.serialize(stream, chats);
        Vector.serialize(stream, users);
    }
}
