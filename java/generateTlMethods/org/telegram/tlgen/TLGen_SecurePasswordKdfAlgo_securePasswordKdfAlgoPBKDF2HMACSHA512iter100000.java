// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_SecurePasswordKdfAlgo_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 extends TLGen_SecurePasswordKdfAlgo {
    public static final int constructor = 0xbbf2dda0;

    public byte[] salt;

    @Override
    public String getName() {
        return "securePasswordKdfAlgoPBKDF2HMACSHA512iter100000";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        salt = stream.readByteArray(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeByteArray(salt);
    }
}
