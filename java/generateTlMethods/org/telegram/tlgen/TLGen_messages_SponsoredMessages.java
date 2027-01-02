// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

import java.util.ArrayList;

public abstract class TLGen_messages_SponsoredMessages extends TLObject {
    public int flags;
    public int posts_between;
    public int first_after_posts;
    public ArrayList<TLGen_SponsoredMessage> messages = new ArrayList<>();
    public ArrayList<TLGen_Chat> chats = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();

    public static TLGen_messages_SponsoredMessages TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("messages.SponsoredMessages", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_messages_SponsoredMessages fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_messages_SponsoredMessages_sponsoredMessages.constructor:
                return new TLGen_messages_SponsoredMessages_sponsoredMessages();
            case TLGen_messages_SponsoredMessages_sponsoredMessages_layer235.constructor:
                return new TLGen_messages_SponsoredMessages_sponsoredMessages_layer235();
            case TLGen_messages_SponsoredMessages_sponsoredMessagesEmpty.constructor:
                return new TLGen_messages_SponsoredMessages_sponsoredMessagesEmpty();
        }
        return null;
    }
}
