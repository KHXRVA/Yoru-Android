// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_InputTonConnectOauthSession extends TLObject {
    public static final int constructor = 0x629f66ce;

    public long session_id;
    public byte[] challenge_answer;
    public byte[] body;
    public TLGen_WalletOwnershipProof proof;

    public static TLGen_InputTonConnectOauthSession TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_InputTonConnectOauthSession result = TLGen_InputTonConnectOauthSession.constructor != constructor ? null : new TLGen_InputTonConnectOauthSession();
        return TLdeserialize("inputTonConnectOauthSession", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "inputTonConnectOauthSession";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        session_id = stream.readInt64(exception);
        challenge_answer = stream.readByteArray(exception);
        body = stream.readByteArray(exception);
        proof = TLGen_WalletOwnershipProof.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(session_id);
        stream.writeByteArray(challenge_answer);
        stream.writeByteArray(body);
        proof.serializeToStream(stream);
    }
}
