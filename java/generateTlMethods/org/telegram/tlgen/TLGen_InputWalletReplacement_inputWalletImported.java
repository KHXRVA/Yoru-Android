// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputWalletReplacement_inputWalletImported extends TLGen_InputWalletReplacement {
    public static final int constructor = 0x66a66a3b;

    private int flags;
    public byte[] public_key;
    public byte[] anchor_public_key;
    public TLGen_WalletOwnershipProof proof;

    @Override
    public String getName() {
        return "inputWalletImported";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        public_key = stream.readByteArray(exception);
        if (hasFlag(flags, FLAG_0)) {
            anchor_public_key = stream.readByteArray(exception);
        }
        proof = TLGen_WalletOwnershipProof.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, anchor_public_key != null);
        stream.writeInt32(flags);
        stream.writeByteArray(public_key);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeByteArray(anchor_public_key);
        }
        proof.serializeToStream(stream);
    }
}
