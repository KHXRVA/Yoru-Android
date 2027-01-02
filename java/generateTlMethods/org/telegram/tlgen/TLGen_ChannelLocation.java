// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_ChannelLocation extends TLObject {
    public static TLGen_ChannelLocation TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("ChannelLocation", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_ChannelLocation fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_ChannelLocation_channelLocation.constructor:
                return new TLGen_ChannelLocation_channelLocation();
            case TLGen_ChannelLocation_channelLocationEmpty.constructor:
                return new TLGen_ChannelLocation_channelLocationEmpty();
        }
        return null;
    }
}
