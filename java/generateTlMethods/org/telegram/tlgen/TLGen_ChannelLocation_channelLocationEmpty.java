// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_ChannelLocation_channelLocationEmpty extends TLGen_ChannelLocation {
    public static final int constructor = 0xbfb5ad8b;

    @Override
    public String getName() {
        return "channelLocationEmpty";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
