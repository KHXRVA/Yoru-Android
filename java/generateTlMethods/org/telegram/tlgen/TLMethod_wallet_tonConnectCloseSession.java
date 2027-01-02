// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_wallet_tonConnectCloseSession extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0xd63f61ce;

    private int flags;
    public long session_id;
    public byte[] body;

    @Override
    public String getName() {
        return "wallet.tonConnectCloseSession";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, body != null);
        stream.writeInt32(flags);
        stream.writeInt64(session_id);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeByteArray(body);
        }
    }
}
