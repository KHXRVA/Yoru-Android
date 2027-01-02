// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_PopularContact extends TLObject {
    public static final int constructor = 0x5ce14175;

    public long client_id;
    public int importers;

    public static TLGen_PopularContact TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_PopularContact result = TLGen_PopularContact.constructor != constructor ? null : new TLGen_PopularContact();
        return TLdeserialize("popularContact", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "popularContact";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        client_id = stream.readInt64(exception);
        importers = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(client_id);
        stream.writeInt32(importers);
    }
}
