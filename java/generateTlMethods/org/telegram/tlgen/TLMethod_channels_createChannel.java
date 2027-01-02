// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_channels_createChannel extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0x91006707;

    public int flags;
    public boolean broadcast;
    public boolean megagroup;
    public boolean for_import;
    public boolean forum;
    public String title;
    public String about;
    public TLGen_InputGeoPoint geo_point;
    public String address;
    public int ttl_period;

    @Override
    public String getName() {
        return "channels.createChannel";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, broadcast);
        flags = setFlag(flags, FLAG_1, megagroup);
        flags = setFlag(flags, FLAG_3, for_import);
        flags = setFlag(flags, FLAG_5, forum);
        stream.writeInt32(flags);
        stream.writeString(title);
        stream.writeString(about);
        if (hasFlag(flags, FLAG_2)) {
            geo_point.serializeToStream(stream);
            stream.writeString(address);
        }
        if (hasFlag(flags, FLAG_4)) {
            stream.writeInt32(ttl_period);
        }
    }
}
