// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

public final class TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionDeleteTopic extends TLGen_ChannelAdminLogEventAction {
    public static final int constructor = 0xae168909;

    public TLRPC.ForumTopic topic;

    @Override
    public String getName() {
        return "channelAdminLogEventActionDeleteTopic";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        topic = TLRPC.ForumTopic.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        topic.serializeToStream(stream);
    }
}
