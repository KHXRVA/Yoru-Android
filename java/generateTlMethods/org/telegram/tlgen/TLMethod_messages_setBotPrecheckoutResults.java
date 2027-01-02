// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_setBotPrecheckoutResults extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0x9c2dd95;

    private int flags;
    public boolean success;
    public long query_id;
    public String error;

    @Override
    public String getName() {
        return "messages.setBotPrecheckoutResults";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, success);
        flags = setFlag(flags, FLAG_0, error != null);
        stream.writeInt32(flags);
        stream.writeInt64(query_id);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(error);
        }
    }
}
