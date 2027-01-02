// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_deleteChatUser extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0xa2185cab;

    private int flags;
    public boolean revoke_history;
    public long chat_id;
    public TLGen_InputUser user_id;

    @Override
    public String getName() {
        return "messages.deleteChatUser";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, revoke_history);
        stream.writeInt32(flags);
        stream.writeInt64(chat_id);
        user_id.serializeToStream(stream);
    }
}
