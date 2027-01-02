// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

public final class TLGen_InputContact extends TLObject {
    public static final int constructor = 0x6a1dc4be;

    public int flags;
    public long client_id;
    public String phone;
    public String first_name;
    public String last_name;
    public TLRPC.TL_textWithEntities note;

    public static TLGen_InputContact TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_InputContact result = TLGen_InputContact.constructor != constructor ? null : new TLGen_InputContact();
        return TLdeserialize("inputPhoneContact", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "inputPhoneContact";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        client_id = stream.readInt64(exception);
        phone = stream.readString(exception);
        first_name = stream.readString(exception);
        last_name = stream.readString(exception);
        if (hasFlag(flags, FLAG_0)) {
            note = TLRPC.TL_textWithEntities.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        stream.writeInt64(client_id);
        stream.writeString(phone);
        stream.writeString(first_name);
        stream.writeString(last_name);
        if (hasFlag(flags, FLAG_0)) {
            note.serializeToStream(stream);
        }
    }
}
