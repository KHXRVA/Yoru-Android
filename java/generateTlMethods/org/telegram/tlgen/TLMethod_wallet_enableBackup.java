// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_wallet_enableBackup extends TLMethod<TLGen_WalletState> {
    public static final int constructor = 0x4500c525;

    private int flags;
    public ArrayList<byte[]> parts = new ArrayList<>();
    public byte[] new_public_key;
    public TLGen_WalletOwnershipProof proof;

    @Override
    public String getName() {
        return "wallet.enableBackup";
    }

    @Override
    public TLGen_WalletState deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_WalletState.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, new_public_key != null);
        flags = setFlag(flags, FLAG_2, proof != null);
        stream.writeInt32(flags);
        Vector.serializeByteArray(stream, parts);
        if (hasFlag(flags, FLAG_1)) {
            stream.writeByteArray(new_public_key);
        }
        if (hasFlag(flags, FLAG_2)) {
            proof.serializeToStream(stream);
        }
    }
}
