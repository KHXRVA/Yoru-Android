// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_messages_ChatFull extends TLObject {
    public static final int constructor = 0xe5d7d19c;

    public TLGen_ChatFull full_chat;
    public ArrayList<TLGen_Chat> chats = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();

    public static TLGen_messages_ChatFull TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_messages_ChatFull result = TLGen_messages_ChatFull.constructor != constructor ? null : new TLGen_messages_ChatFull();
        return TLdeserialize("messages.chatFull", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "messages.chatFull";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        full_chat = TLGen_ChatFull.TLdeserialize(stream, stream.readInt32(exception), exception);
        chats = Vector.deserialize(stream, TLGen_Chat::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        full_chat.serializeToStream(stream);
        Vector.serialize(stream, chats);
        Vector.serialize(stream, users);
    }
}
