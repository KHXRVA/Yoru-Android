// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_users_suggestBirthday extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0xfc533372;

    public TLGen_InputUser id;
    public TLGen_Birthday birthday;

    @Override
    public String getName() {
        return "users.suggestBirthday";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        id.serializeToStream(stream);
        birthday.serializeToStream(stream);
    }
}
