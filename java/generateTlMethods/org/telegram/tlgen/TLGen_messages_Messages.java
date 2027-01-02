// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

import java.util.ArrayList;

public abstract class TLGen_messages_Messages extends TLObject {
    public ArrayList<TLRPC.Message> messages = new ArrayList<>();
    public ArrayList<TLGen_Chat> chats = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();
    public int flags;
    public int pts;
    public int count;
    public int next_rate;
    public int offset_id_offset;
    public ArrayList<TLRPC.Document> animatedEmoji;
    public TLGen_SearchPostsFlood search_flood;

    public static TLGen_messages_Messages TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("messages.Messages", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_messages_Messages fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_messages_Messages_channelMessages.constructor:
                return new TLGen_messages_Messages_channelMessages();
            case TLGen_messages_Messages_messages.constructor:
                return new TLGen_messages_Messages_messages();
            case TLRPC.TL_messages_messages_layer215.constructor:
                return new TLRPC.TL_messages_messages_layer215();
            case TLGen_messages_Messages_messagesNotModified.constructor:
                return new TLGen_messages_Messages_messagesNotModified();
            case TLGen_messages_Messages_messagesSlice.constructor:
                return new TLGen_messages_Messages_messagesSlice();
            case TLRPC.TL_messages_messagesSlice_layer215.constructor:
                return new TLRPC.TL_messages_messagesSlice_layer215();
            case TLRPC.TL_messages_messagesSlice_layer210.constructor:
                return new TLRPC.TL_messages_messagesSlice_layer210();
        }
        return null;
    }
}
