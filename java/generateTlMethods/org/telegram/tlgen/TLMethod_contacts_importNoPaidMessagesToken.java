// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_contacts_importNoPaidMessagesToken extends TLMethod<TLGen_User> {
    public static final int constructor = 0x35a7c6ca;

    public TLGen_InputUser user_id;
    public String token;

    @Override
    public String getName() {
        return "contacts.importNoPaidMessagesToken";
    }

    @Override
    public TLGen_User deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_User.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        user_id.serializeToStream(stream);
        stream.writeString(token);
    }
}
