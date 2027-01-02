// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_contacts_SponsoredPeers_sponsoredPeersEmpty extends TLGen_contacts_SponsoredPeers {
    public static final int constructor = 0xea32b4b1;

    @Override
    public String getName() {
        return "contacts.sponsoredPeersEmpty";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
