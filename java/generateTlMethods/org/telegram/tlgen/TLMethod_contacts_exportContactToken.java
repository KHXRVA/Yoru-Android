// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_contacts_exportContactToken extends TLMethod<TLGen_ExportedContactToken> {
    public static final int constructor = 0xf8654027;

    @Override
    public String getName() {
        return "contacts.exportContactToken";
    }

    @Override
    public TLGen_ExportedContactToken deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_ExportedContactToken.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
