// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_SecureData extends TLObject {
    public static final int constructor = 0x8aeabec3;

    public byte[] data;
    public byte[] data_hash;
    public byte[] secret;

    public static TLGen_SecureData TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_SecureData result = TLGen_SecureData.constructor != constructor ? null : new TLGen_SecureData();
        return TLdeserialize("secureData", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "secureData";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        data = stream.readByteArray(exception);
        data_hash = stream.readByteArray(exception);
        secret = stream.readByteArray(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeByteArray(data);
        stream.writeByteArray(data_hash);
        stream.writeByteArray(secret);
    }
}
