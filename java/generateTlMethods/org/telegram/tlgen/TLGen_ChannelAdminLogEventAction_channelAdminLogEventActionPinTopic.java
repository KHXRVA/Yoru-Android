// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

public final class TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionPinTopic extends TLGen_ChannelAdminLogEventAction {
    public static final int constructor = 0x5d8d353b;

    private int flags;
    public TLRPC.ForumTopic prev_topic;
    public TLRPC.ForumTopic new_topic;

    @Override
    public String getName() {
        return "channelAdminLogEventActionPinTopic";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_0)) {
            prev_topic = TLRPC.ForumTopic.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            new_topic = TLRPC.ForumTopic.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            prev_topic.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_1)) {
            new_topic.serializeToStream(stream);
        }
    }
}
