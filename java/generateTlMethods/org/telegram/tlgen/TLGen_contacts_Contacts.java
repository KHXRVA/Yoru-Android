// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

import java.util.ArrayList;

public abstract class TLGen_contacts_Contacts extends TLObject {
    public ArrayList<TLGen_Contact> contacts = new ArrayList<>();
    public int saved_count;
    public ArrayList<TLGen_User> users = new ArrayList<>();

    public static TLGen_contacts_Contacts TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("contacts.Contacts", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_contacts_Contacts fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_contacts_Contacts_contacts.constructor:
                return new TLGen_contacts_Contacts_contacts();
            case TLGen_contacts_Contacts_contactsNotModified.constructor:
                return new TLGen_contacts_Contacts_contactsNotModified();
        }
        return null;
    }
}
