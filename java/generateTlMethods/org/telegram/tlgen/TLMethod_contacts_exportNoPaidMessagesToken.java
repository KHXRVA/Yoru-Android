// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_contacts_exportNoPaidMessagesToken extends TLMethod<TLGen_ExportedNoPaidMessagesToken> {
    public static final int constructor = 0x83c586ae;

    private int flags;
    public boolean revoke;
    public boolean temporary;

    @Override
    public String getName() {
        return "contacts.exportNoPaidMessagesToken";
    }

    @Override
    public TLGen_ExportedNoPaidMessagesToken deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_ExportedNoPaidMessagesToken.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, revoke);
        flags = setFlag(flags, FLAG_1, temporary);
        stream.writeInt32(flags);
    }
}
