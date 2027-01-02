// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_auth_signUp extends TLMethod<TLGen_auth_Authorization> {
    public static final int constructor = 0xaac7b717;

    private int flags;
    public boolean no_joined_notifications;
    public boolean auto_code_entry;
    public String phone_number;
    public String phone_code_hash;
    public String first_name;
    public String last_name;

    @Override
    public String getName() {
        return "auth.signUp";
    }

    @Override
    public TLGen_auth_Authorization deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_auth_Authorization.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, no_joined_notifications);
        flags = setFlag(flags, FLAG_1, auto_code_entry);
        stream.writeInt32(flags);
        stream.writeString(phone_number);
        stream.writeString(phone_code_hash);
        stream.writeString(first_name);
        stream.writeString(last_name);
    }
}
