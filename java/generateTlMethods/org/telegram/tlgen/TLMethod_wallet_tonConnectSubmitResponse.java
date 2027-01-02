// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_wallet_tonConnectSubmitResponse extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0xfac67d3c;

    private int flags;
    public long session_id;
    public int msg_id;
    public byte[] body;
    public String trace_id;

    @Override
    public String getName() {
        return "wallet.tonConnectSubmitResponse";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, trace_id != null);
        stream.writeInt32(flags);
        stream.writeInt64(session_id);
        stream.writeInt32(msg_id);
        stream.writeByteArray(body);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(trace_id);
        }
    }
}
