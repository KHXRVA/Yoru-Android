// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_wallet_tonConnectClaimRequest extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0x66b57b41;

    private int flags;
    public boolean declined;
    public long session_id;
    public int msg_id;
    public String app_request_id;
    public byte[] challenge_answer;

    @Override
    public String getName() {
        return "wallet.tonConnectClaimRequest";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, declined);
        flags = setFlag(flags, FLAG_0, challenge_answer != null);
        stream.writeInt32(flags);
        stream.writeInt64(session_id);
        stream.writeInt32(msg_id);
        stream.writeString(app_request_id);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeByteArray(challenge_answer);
        }
    }
}
