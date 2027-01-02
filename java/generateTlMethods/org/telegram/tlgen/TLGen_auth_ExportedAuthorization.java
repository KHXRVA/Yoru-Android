// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_auth_ExportedAuthorization extends TLObject {
    public static final int constructor = 0xb434e2b8;

    public long id;
    public byte[] bytes;

    public static TLGen_auth_ExportedAuthorization TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_auth_ExportedAuthorization result = TLGen_auth_ExportedAuthorization.constructor != constructor ? null : new TLGen_auth_ExportedAuthorization();
        return TLdeserialize("auth.exportedAuthorization", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "auth.exportedAuthorization";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        id = stream.readInt64(exception);
        bytes = stream.readByteArray(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(id);
        stream.writeByteArray(bytes);
    }
}
