// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateChatUserTyping extends TLGen_Update {
    public static final int constructor = 0x83487af0;

    public long chat_id;
    public TLGen_Peer from_id;
    public TLGen_SendMessageAction action;

    @Override
    public String getName() {
        return "updateChatUserTyping";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        chat_id = stream.readInt64(exception);
        from_id = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        action = TLGen_SendMessageAction.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(chat_id);
        from_id.serializeToStream(stream);
        action.serializeToStream(stream);
    }
}
