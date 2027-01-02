// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_contacts_TopPeers_topPeersDisabled extends TLGen_contacts_TopPeers {
    public static final int constructor = 0xb52c939d;

    @Override
    public String getName() {
        return "contacts.topPeersDisabled";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
