// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_ChannelLocation_channelLocation extends TLGen_ChannelLocation {
    public static final int constructor = 0x209b82db;

    public TLGen_GeoPoint geo_point;
    public String address;

    @Override
    public String getName() {
        return "channelLocation";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        geo_point = TLGen_GeoPoint.TLdeserialize(stream, stream.readInt32(exception), exception);
        address = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        geo_point.serializeToStream(stream);
        stream.writeString(address);
    }
}
