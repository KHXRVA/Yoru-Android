// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_ImportedContact extends TLObject {
    public static final int constructor = 0xc13e3c50;

    public long user_id;
    public long client_id;

    public static TLGen_ImportedContact TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_ImportedContact result = TLGen_ImportedContact.constructor != constructor ? null : new TLGen_ImportedContact();
        return TLdeserialize("importedContact", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "importedContact";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        user_id = stream.readInt64(exception);
        client_id = stream.readInt64(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(user_id);
        stream.writeInt64(client_id);
    }
}
