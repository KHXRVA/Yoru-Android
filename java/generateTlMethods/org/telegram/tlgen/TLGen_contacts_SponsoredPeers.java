// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_contacts_SponsoredPeers extends TLObject {
    public static TLGen_contacts_SponsoredPeers TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("contacts.SponsoredPeers", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_contacts_SponsoredPeers fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_contacts_SponsoredPeers_sponsoredPeers.constructor:
                return new TLGen_contacts_SponsoredPeers_sponsoredPeers();
            case TLGen_contacts_SponsoredPeers_sponsoredPeersEmpty.constructor:
                return new TLGen_contacts_SponsoredPeers_sponsoredPeersEmpty();
        }
        return null;
    }
}
