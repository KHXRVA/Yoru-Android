// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

public final class TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionEditTopic extends TLGen_ChannelAdminLogEventAction {
    public static final int constructor = 0xf06fe208;

    public TLRPC.ForumTopic prev_topic;
    public TLRPC.ForumTopic new_topic;

    @Override
    public String getName() {
        return "channelAdminLogEventActionEditTopic";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        prev_topic = TLRPC.ForumTopic.TLdeserialize(stream, stream.readInt32(exception), exception);
        new_topic = TLRPC.ForumTopic.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        prev_topic.serializeToStream(stream);
        new_topic.serializeToStream(stream);
    }
}
