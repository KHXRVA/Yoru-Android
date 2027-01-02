// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_PasswordKdfAlgo_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow extends TLGen_PasswordKdfAlgo {
    public static final int constructor = 0x3a912d4a;

    public byte[] salt1;
    public byte[] salt2;
    public int g;
    public byte[] p;

    @Override
    public String getName() {
        return "passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        salt1 = stream.readByteArray(exception);
        salt2 = stream.readByteArray(exception);
        g = stream.readInt32(exception);
        p = stream.readByteArray(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeByteArray(salt1);
        stream.writeByteArray(salt2);
        stream.writeInt32(g);
        stream.writeByteArray(p);
    }
}
