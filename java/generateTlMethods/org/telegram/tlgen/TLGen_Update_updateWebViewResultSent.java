// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateWebViewResultSent extends TLGen_Update {
    public static final int constructor = 0x1592b79d;

    public long query_id;

    @Override
    public String getName() {
        return "updateWebViewResultSent";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        query_id = stream.readInt64(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(query_id);
    }
}
