// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

public final class TLMethod_contacts_addContact extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0xd9ba2e54;

    private int flags;
    public boolean add_phone_privacy_exception;
    public TLGen_InputUser id;
    public String first_name;
    public String last_name;
    public String phone;
    public TLRPC.TL_textWithEntities note;

    @Override
    public String getName() {
        return "contacts.addContact";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, add_phone_privacy_exception);
        flags = setFlag(flags, FLAG_1, note != null);
        stream.writeInt32(flags);
        id.serializeToStream(stream);
        stream.writeString(first_name);
        stream.writeString(last_name);
        stream.writeString(phone);
        if (hasFlag(flags, FLAG_1)) {
            note.serializeToStream(stream);
        }
    }
}
