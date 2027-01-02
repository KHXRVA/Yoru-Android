// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

import java.util.ArrayList;

public abstract class TLGen_messages_Dialogs extends TLObject {
    public ArrayList<TLGen_Dialog> dialogs = new ArrayList<>();
    public ArrayList<TLRPC.Message> messages = new ArrayList<>();
    public ArrayList<TLGen_Chat> chats = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();
    public int count;

    public static TLGen_messages_Dialogs TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("messages.Dialogs", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_messages_Dialogs fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_messages_Dialogs_dialogs.constructor:
                return new TLGen_messages_Dialogs_dialogs();
            case TLGen_messages_Dialogs_dialogsNotModified.constructor:
                return new TLGen_messages_Dialogs_dialogsNotModified();
            case TLGen_messages_Dialogs_dialogsSlice.constructor:
                return new TLGen_messages_Dialogs_dialogsSlice();
        }
        return null;
    }
}
