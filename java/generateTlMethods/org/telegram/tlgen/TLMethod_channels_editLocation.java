// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_channels_editLocation extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0x58e63f6d;

    public TLGen_InputChannel channel;
    public TLGen_InputGeoPoint geo_point;
    public String address;

    @Override
    public String getName() {
        return "channels.editLocation";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        channel.serializeToStream(stream);
        geo_point.serializeToStream(stream);
        stream.writeString(address);
    }
}
