// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_auth_requestFirebaseSms extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0x8e39261e;

    private int flags;
    public String phone_number;
    public String phone_code_hash;
    public String safety_net_token;
    public String play_integrity_token;
    public String ios_push_secret;

    @Override
    public String getName() {
        return "auth.requestFirebaseSms";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, safety_net_token != null);
        flags = setFlag(flags, FLAG_2, play_integrity_token != null);
        flags = setFlag(flags, FLAG_1, ios_push_secret != null);
        stream.writeInt32(flags);
        stream.writeString(phone_number);
        stream.writeString(phone_code_hash);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(safety_net_token);
        }
        if (hasFlag(flags, FLAG_2)) {
            stream.writeString(play_integrity_token);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeString(ios_push_secret);
        }
    }
}
