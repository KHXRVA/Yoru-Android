// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_contacts_TopPeers extends TLObject {
    public static TLGen_contacts_TopPeers TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("contacts.TopPeers", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_contacts_TopPeers fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_contacts_TopPeers_topPeers.constructor:
                return new TLGen_contacts_TopPeers_topPeers();
            case TLGen_contacts_TopPeers_topPeersDisabled.constructor:
                return new TLGen_contacts_TopPeers_topPeersDisabled();
            case TLGen_contacts_TopPeers_topPeersNotModified.constructor:
                return new TLGen_contacts_TopPeers_topPeersNotModified();
        }
        return null;
    }
}
