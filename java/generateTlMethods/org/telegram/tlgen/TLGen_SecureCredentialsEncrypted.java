// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_SecureCredentialsEncrypted extends TLObject {
    public static final int constructor = 0x33f0ea47;

    public byte[] data;
    public byte[] hash;
    public byte[] secret;

    public static TLGen_SecureCredentialsEncrypted TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_SecureCredentialsEncrypted result = TLGen_SecureCredentialsEncrypted.constructor != constructor ? null : new TLGen_SecureCredentialsEncrypted();
        return TLdeserialize("secureCredentialsEncrypted", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "secureCredentialsEncrypted";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        data = stream.readByteArray(exception);
        hash = stream.readByteArray(exception);
        secret = stream.readByteArray(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeByteArray(data);
        stream.writeByteArray(hash);
        stream.writeByteArray(secret);
    }
}
