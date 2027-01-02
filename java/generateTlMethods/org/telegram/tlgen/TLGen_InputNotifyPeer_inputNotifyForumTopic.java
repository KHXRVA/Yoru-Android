// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputNotifyPeer_inputNotifyForumTopic extends TLGen_InputNotifyPeer {
    public static final int constructor = 0x5c467992;

    public TLGen_InputPeer peer;
    public int top_msg_id;

    @Override
    public String getName() {
        return "inputNotifyForumTopic";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        peer = TLGen_InputPeer.TLdeserialize(stream, stream.readInt32(exception), exception);
        top_msg_id = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        stream.writeInt32(top_msg_id);
    }
}
