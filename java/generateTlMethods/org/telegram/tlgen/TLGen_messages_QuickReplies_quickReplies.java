// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_messages_QuickReplies_quickReplies extends TLGen_messages_QuickReplies {
    public static final int constructor = 0xc68d6695;

    public ArrayList<TLGen_QuickReply> quick_replies = new ArrayList<>();
    public ArrayList<TLRPC.Message> messages = new ArrayList<>();
    public ArrayList<TLGen_Chat> chats = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();

    @Override
    public String getName() {
        return "messages.quickReplies";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        quick_replies = Vector.deserialize(stream, TLGen_QuickReply::TLdeserialize, exception);
        messages = Vector.deserialize(stream, TLRPC.Message::TLdeserialize, exception);
        chats = Vector.deserialize(stream, TLGen_Chat::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, quick_replies);
        Vector.serialize(stream, messages);
        Vector.serialize(stream, chats);
        Vector.serialize(stream, users);
    }
}
