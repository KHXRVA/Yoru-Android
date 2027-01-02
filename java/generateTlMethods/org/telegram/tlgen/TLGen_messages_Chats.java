// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

import java.util.ArrayList;

public abstract class TLGen_messages_Chats extends TLObject {
    public ArrayList<TLGen_Chat> chats = new ArrayList<>();
    public int count;

    public static TLGen_messages_Chats TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("messages.Chats", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_messages_Chats fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_messages_Chats_chats.constructor:
                return new TLGen_messages_Chats_chats();
            case TLGen_messages_Chats_chatsSlice.constructor:
                return new TLGen_messages_Chats_chatsSlice();
        }
        return null;
    }
}
