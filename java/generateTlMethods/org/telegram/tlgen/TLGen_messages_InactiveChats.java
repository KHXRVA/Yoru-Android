// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_messages_InactiveChats extends TLObject {
    public static final int constructor = 0xa927fec5;

    public ArrayList<Integer> dates = new ArrayList<>();
    public ArrayList<TLGen_Chat> chats = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();

    public static TLGen_messages_InactiveChats TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_messages_InactiveChats result = TLGen_messages_InactiveChats.constructor != constructor ? null : new TLGen_messages_InactiveChats();
        return TLdeserialize("messages.inactiveChats", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "messages.inactiveChats";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        dates = Vector.deserializeInt(stream, exception);
        chats = Vector.deserialize(stream, TLGen_Chat::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serializeInt(stream, dates);
        Vector.serialize(stream, chats);
        Vector.serialize(stream, users);
    }
}
