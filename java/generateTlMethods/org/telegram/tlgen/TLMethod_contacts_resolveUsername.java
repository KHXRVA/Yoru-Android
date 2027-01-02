// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_contacts_resolveUsername extends TLMethod<TLGen_contacts_ResolvedPeer> {
    public static final int constructor = 0x725afbbc;

    private int flags;
    public String username;
    public String referer;

    @Override
    public String getName() {
        return "contacts.resolveUsername";
    }

    @Override
    public TLGen_contacts_ResolvedPeer deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_contacts_ResolvedPeer.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, referer != null);
        stream.writeInt32(flags);
        stream.writeString(username);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(referer);
        }
    }
}
