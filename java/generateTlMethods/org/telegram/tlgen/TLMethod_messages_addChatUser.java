// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_addChatUser extends TLMethod<TLGen_messages_InvitedUsers> {
    public static final int constructor = 0xcbc6d107;

    public long chat_id;
    public TLGen_InputUser user_id;
    public int fwd_limit;

    @Override
    public String getName() {
        return "messages.addChatUser";
    }

    @Override
    public TLGen_messages_InvitedUsers deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_InvitedUsers.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(chat_id);
        user_id.serializeToStream(stream);
        stream.writeInt32(fwd_limit);
    }
}
