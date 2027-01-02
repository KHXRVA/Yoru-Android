// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_SecureSecretSettings extends TLObject {
    public static final int constructor = 0x1527bcac;

    public TLGen_SecurePasswordKdfAlgo secure_algo;
    public byte[] secure_secret;
    public long secure_secret_id;

    public static TLGen_SecureSecretSettings TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_SecureSecretSettings result = TLGen_SecureSecretSettings.constructor != constructor ? null : new TLGen_SecureSecretSettings();
        return TLdeserialize("secureSecretSettings", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "secureSecretSettings";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        secure_algo = TLGen_SecurePasswordKdfAlgo.TLdeserialize(stream, stream.readInt32(exception), exception);
        secure_secret = stream.readByteArray(exception);
        secure_secret_id = stream.readInt64(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        secure_algo.serializeToStream(stream);
        stream.writeByteArray(secure_secret);
        stream.writeInt64(secure_secret_id);
    }
}
