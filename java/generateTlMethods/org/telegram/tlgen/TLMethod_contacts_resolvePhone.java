// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_contacts_resolvePhone extends TLMethod<TLGen_contacts_ResolvedPeer> {
    public static final int constructor = 0x8af94344;

    public String phone;

    @Override
    public String getName() {
        return "contacts.resolvePhone";
    }

    @Override
    public TLGen_contacts_ResolvedPeer deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_contacts_ResolvedPeer.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(phone);
    }
}
