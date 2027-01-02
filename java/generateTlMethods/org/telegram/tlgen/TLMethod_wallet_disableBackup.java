// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_wallet_disableBackup extends TLMethod<TLGen_WalletState> {
    public static final int constructor = 0xb0bf0da;

    private int flags;
    public TLGen_InputCheckPasswordSRP password;
    public byte[] new_public_key;
    public TLGen_WalletOwnershipProof proof;

    @Override
    public String getName() {
        return "wallet.disableBackup";
    }

    @Override
    public TLGen_WalletState deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_WalletState.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, password != null);
        flags = setFlag(flags, FLAG_1, new_public_key != null);
        flags = setFlag(flags, FLAG_2, proof != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            password.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeByteArray(new_public_key);
        }
        if (hasFlag(flags, FLAG_2)) {
            proof.serializeToStream(stream);
        }
    }
}
