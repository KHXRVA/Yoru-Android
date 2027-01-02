// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_account_changeAuthorizationSettings extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0x40f48462;

    public int flags;
    public boolean confirmed;
    public long hash;
    public boolean encrypted_requests_disabled;
    public boolean call_requests_disabled;

    @Override
    public String getName() {
        return "account.changeAuthorizationSettings";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_3, confirmed);
        stream.writeInt32(flags);
        stream.writeInt64(hash);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeBool(encrypted_requests_disabled);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeBool(call_requests_disabled);
        }
    }
}
