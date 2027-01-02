// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_auth_exportAuthorization extends TLMethod<TLGen_auth_ExportedAuthorization> {
    public static final int constructor = 0xe5bfffcd;

    public int dc_id;

    @Override
    public String getName() {
        return "auth.exportAuthorization";
    }

    @Override
    public TLGen_auth_ExportedAuthorization deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_auth_ExportedAuthorization.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(dc_id);
    }
}
