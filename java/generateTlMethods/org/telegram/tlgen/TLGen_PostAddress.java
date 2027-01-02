// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_PostAddress extends TLObject {
    public static final int constructor = 0x1e8caaeb;

    public String street_line1;
    public String street_line2;
    public String city;
    public String state;
    public String country_iso2;
    public String post_code;

    public static TLGen_PostAddress TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_PostAddress result = TLGen_PostAddress.constructor != constructor ? null : new TLGen_PostAddress();
        return TLdeserialize("postAddress", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "postAddress";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        street_line1 = stream.readString(exception);
        street_line2 = stream.readString(exception);
        city = stream.readString(exception);
        state = stream.readString(exception);
        country_iso2 = stream.readString(exception);
        post_code = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(street_line1);
        stream.writeString(street_line2);
        stream.writeString(city);
        stream.writeString(state);
        stream.writeString(country_iso2);
        stream.writeString(post_code);
    }
}
