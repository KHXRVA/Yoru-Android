// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_wallet_EncryptedSecretPhrasePart extends TLObject {
    public static final int constructor = 0x18e82537;

    public byte[] data;

    public static TLGen_wallet_EncryptedSecretPhrasePart TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_wallet_EncryptedSecretPhrasePart result = TLGen_wallet_EncryptedSecretPhrasePart.constructor != constructor ? null : new TLGen_wallet_EncryptedSecretPhrasePart();
        return TLdeserialize("wallet.encryptedSecretPhrasePart", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "wallet.encryptedSecretPhrasePart";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        data = stream.readByteArray(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeByteArray(data);
    }
}
