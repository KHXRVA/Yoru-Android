// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

import java.util.ArrayList;

public abstract class TLGen_contacts_Blocked extends TLObject {
    public ArrayList<TLGen_PeerBlocked> blocked = new ArrayList<>();
    public ArrayList<TLGen_Chat> chats = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();
    public int count;

    public static TLGen_contacts_Blocked TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("contacts.Blocked", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_contacts_Blocked fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_contacts_Blocked_blocked.constructor:
                return new TLGen_contacts_Blocked_blocked();
            case TLGen_contacts_Blocked_blockedSlice.constructor:
                return new TLGen_contacts_Blocked_blockedSlice();
        }
        return null;
    }
}
