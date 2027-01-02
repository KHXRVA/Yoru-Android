// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_wallet_getProofChallenge extends TLMethod<TLGen_wallet_ProofChallenge> {
    public static final int constructor = 0x2025e697;

    @Override
    public String getName() {
        return "wallet.getProofChallenge";
    }

    @Override
    public TLGen_wallet_ProofChallenge deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_wallet_ProofChallenge.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
