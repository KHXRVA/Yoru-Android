// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_help_Country extends TLObject {
    public static final int constructor = 0xc3878e23;

    private int flags;
    public boolean hidden;
    public String iso2;
    public String default_name;
    public String name;
    public ArrayList<TLGen_help_CountryCode> country_codes = new ArrayList<>();

    public static TLGen_help_Country TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_help_Country result = TLGen_help_Country.constructor != constructor ? null : new TLGen_help_Country();
        return TLdeserialize("help.country", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "help.country";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        hidden = hasFlag(flags, FLAG_0);
        iso2 = stream.readString(exception);
        default_name = stream.readString(exception);
        if (hasFlag(flags, FLAG_1)) {
            name = stream.readString(exception);
        }
        country_codes = Vector.deserialize(stream, TLGen_help_CountryCode::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, hidden);
        stream.writeInt32(flags);
        stream.writeString(iso2);
        stream.writeString(default_name);
        if (hasFlag(flags, FLAG_1)) {
            stream.writeString(name);
        }
        Vector.serialize(stream, country_codes);
    }
}
