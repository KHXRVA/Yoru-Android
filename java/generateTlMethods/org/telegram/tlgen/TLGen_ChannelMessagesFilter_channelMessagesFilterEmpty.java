// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_ChannelMessagesFilter_channelMessagesFilterEmpty extends TLGen_ChannelMessagesFilter {
    public static final int constructor = 0x94d42ee7;

    @Override
    public String getName() {
        return "channelMessagesFilterEmpty";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
