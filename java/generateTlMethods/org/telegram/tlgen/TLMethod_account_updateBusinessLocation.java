// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_account_updateBusinessLocation extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0x9e6b131a;

    private int flags;
    public TLGen_InputGeoPoint geo_point;
    public String address;

    @Override
    public String getName() {
        return "account.updateBusinessLocation";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, geo_point != null);
        flags = setFlag(flags, FLAG_0, address != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_1)) {
            geo_point.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(address);
        }
    }
}
