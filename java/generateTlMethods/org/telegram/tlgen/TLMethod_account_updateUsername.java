// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_account_updateUsername extends TLMethod<TLGen_User> {
    public static final int constructor = 0x3e0bdd7c;

    public String username;

    @Override
    public String getName() {
        return "account.updateUsername";
    }

    @Override
    public TLGen_User deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_User.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(username);
    }
}
