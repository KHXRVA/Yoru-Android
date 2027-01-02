// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_getCommonChats extends TLMethod<TLGen_messages_Chats> {
    public static final int constructor = 0xe40ca104;

    public TLGen_InputUser user_id;
    public long max_id;
    public int limit;

    @Override
    public String getName() {
        return "messages.getCommonChats";
    }

    @Override
    public TLGen_messages_Chats deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_Chats.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        user_id.serializeToStream(stream);
        stream.writeInt64(max_id);
        stream.writeInt32(limit);
    }
}
