// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_wallet_ProofChallenge extends TLObject {
    public static final int constructor = 0x99e41707;

    public String payload;
    public int expires;
    public String domain;

    public static TLGen_wallet_ProofChallenge TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_wallet_ProofChallenge result = TLGen_wallet_ProofChallenge.constructor != constructor ? null : new TLGen_wallet_ProofChallenge();
        return TLdeserialize("wallet.proofChallenge", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "wallet.proofChallenge";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        payload = stream.readString(exception);
        expires = stream.readInt32(exception);
        domain = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(payload);
        stream.writeInt32(expires);
        stream.writeString(domain);
    }
}
