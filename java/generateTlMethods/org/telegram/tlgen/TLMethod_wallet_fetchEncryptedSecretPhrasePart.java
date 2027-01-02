// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_wallet_fetchEncryptedSecretPhrasePart extends TLMethod<TLGen_wallet_EncryptedSecretPhrasePart> {
    public static final int constructor = 0xf53925cf;

    public String token;
    public byte[] public_key;

    @Override
    public String getName() {
        return "wallet.fetchEncryptedSecretPhrasePart";
    }

    @Override
    public TLGen_wallet_EncryptedSecretPhrasePart deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_wallet_EncryptedSecretPhrasePart.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(token);
        stream.writeByteArray(public_key);
    }
}
