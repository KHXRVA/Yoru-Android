// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_editChatPhoto extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0x35ddd674;

    public long chat_id;
    public TLGen_InputChatPhoto photo;

    @Override
    public String getName() {
        return "messages.editChatPhoto";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(chat_id);
        photo.serializeToStream(stream);
    }
}
