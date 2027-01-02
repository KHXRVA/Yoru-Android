// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_Update_updateChannelReadMessagesContents extends TLGen_Update {
    public static final int constructor = 0x25f324f7;

    private int flags;
    public long channel_id;
    public int top_msg_id;
    public TLGen_Peer saved_peer_id;
    public ArrayList<Integer> messages = new ArrayList<>();

    @Override
    public String getName() {
        return "updateChannelReadMessagesContents";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        channel_id = stream.readInt64(exception);
        if (hasFlag(flags, FLAG_0)) {
            top_msg_id = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            saved_peer_id = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        messages = Vector.deserializeInt(stream, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, saved_peer_id != null);
        stream.writeInt32(flags);
        stream.writeInt64(channel_id);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt32(top_msg_id);
        }
        if (hasFlag(flags, FLAG_1)) {
            saved_peer_id.serializeToStream(stream);
        }
        Vector.serializeInt(stream, messages);
    }
}
