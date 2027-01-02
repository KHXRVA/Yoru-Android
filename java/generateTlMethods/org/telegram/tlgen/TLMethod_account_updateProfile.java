// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_account_updateProfile extends TLMethod<TLGen_User> {
    public static final int constructor = 0x78515775;

    private int flags;
    public String first_name;
    public String last_name;
    public String about;

    @Override
    public String getName() {
        return "account.updateProfile";
    }

    @Override
    public TLGen_User deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_User.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, first_name != null);
        flags = setFlag(flags, FLAG_1, last_name != null);
        flags = setFlag(flags, FLAG_2, about != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(first_name);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeString(last_name);
        }
        if (hasFlag(flags, FLAG_2)) {
            stream.writeString(about);
        }
    }
}
