// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_SecurePasswordKdfAlgo_securePasswordKdfAlgoSHA512 extends TLGen_SecurePasswordKdfAlgo {
    public static final int constructor = 0x86471d92;

    public byte[] salt;

    @Override
    public String getName() {
        return "securePasswordKdfAlgoSHA512";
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
