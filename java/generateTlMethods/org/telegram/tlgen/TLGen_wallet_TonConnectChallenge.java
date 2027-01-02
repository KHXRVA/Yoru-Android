// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_wallet_TonConnectChallenge extends TLObject {
    public static final int constructor = 0x4bc89693;

    public byte[] challenge;
    public long event_id;

    public static TLGen_wallet_TonConnectChallenge TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_wallet_TonConnectChallenge result = TLGen_wallet_TonConnectChallenge.constructor != constructor ? null : new TLGen_wallet_TonConnectChallenge();
        return TLdeserialize("wallet.tonConnectChallenge", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "wallet.tonConnectChallenge";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        challenge = stream.readByteArray(exception);
        event_id = stream.readInt64(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeByteArray(challenge);
        stream.writeInt64(event_id);
    }
}
