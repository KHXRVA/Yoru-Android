// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_contacts_getSponsoredPeers extends TLMethod<TLGen_contacts_SponsoredPeers> {
    public static final int constructor = 0xb6c8c393;

    public String q;

    @Override
    public String getName() {
        return "contacts.getSponsoredPeers";
    }

    @Override
    public TLGen_contacts_SponsoredPeers deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_contacts_SponsoredPeers.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(q);
    }
}
