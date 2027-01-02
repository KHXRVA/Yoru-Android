// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_ChannelMessagesFilter extends TLObject {
    public static TLGen_ChannelMessagesFilter TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("ChannelMessagesFilter", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_ChannelMessagesFilter fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_ChannelMessagesFilter_channelMessagesFilter.constructor:
                return new TLGen_ChannelMessagesFilter_channelMessagesFilter();
            case TLGen_ChannelMessagesFilter_channelMessagesFilterEmpty.constructor:
                return new TLGen_ChannelMessagesFilter_channelMessagesFilterEmpty();
        }
        return null;
    }
}
