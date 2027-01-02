// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_editChatAdmin extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0xa85bd1c2;

    public long chat_id;
    public TLGen_InputUser user_id;
    public boolean is_admin;

    @Override
    public String getName() {
        return "messages.editChatAdmin";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(chat_id);
        user_id.serializeToStream(stream);
        stream.writeBool(is_admin);
    }
}
