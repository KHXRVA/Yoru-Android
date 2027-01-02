// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateChannelUserTyping extends TLGen_Update {
    public static final int constructor = 0x8c88c923;

    private int flags;
    public long channel_id;
    public int top_msg_id;
    public TLGen_Peer from_id;
    public TLGen_SendMessageAction action;

    @Override
    public String getName() {
        return "updateChannelUserTyping";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        channel_id = stream.readInt64(exception);
        if (hasFlag(flags, FLAG_0)) {
            top_msg_id = stream.readInt32(exception);
        }
        from_id = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        action = TLGen_SendMessageAction.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        stream.writeInt64(channel_id);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt32(top_msg_id);
        }
        from_id.serializeToStream(stream);
        action.serializeToStream(stream);
    }
}
