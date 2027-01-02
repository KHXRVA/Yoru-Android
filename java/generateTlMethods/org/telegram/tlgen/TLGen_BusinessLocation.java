// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_BusinessLocation extends TLObject {
    public static final int constructor = 0xac5c1af7;

    public int flags;
    public TLGen_GeoPoint geo_point;
    public String address;

    public static TLGen_BusinessLocation TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_BusinessLocation result = TLGen_BusinessLocation.constructor != constructor ? null : new TLGen_BusinessLocation();
        return TLdeserialize("businessLocation", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "businessLocation";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_0)) {
            geo_point = TLGen_GeoPoint.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        address = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            geo_point.serializeToStream(stream);
        }
        stream.writeString(address);
    }
}
