// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_wallet_tonConnectSubmitConnectResult extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0xc2c00779;

    private int flags;
    public boolean error;
    public long session_id;
    public byte[] challenge_answer;
    public byte[] body;
    public String trace_id;

    @Override
    public String getName() {
        return "wallet.tonConnectSubmitConnectResult";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, error);
        flags = setFlag(flags, FLAG_1, trace_id != null);
        stream.writeInt32(flags);
        stream.writeInt64(session_id);
        stream.writeByteArray(challenge_answer);
        stream.writeByteArray(body);
        if (hasFlag(flags, FLAG_1)) {
            stream.writeString(trace_id);
        }
    }
}
