// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_help_CountryCode extends TLObject {
    public static final int constructor = 0x4203c5ef;

    private int flags;
    public String country_code;
    public ArrayList<String> prefixes = new ArrayList<>();
    public ArrayList<String> patterns = new ArrayList<>();

    public static TLGen_help_CountryCode TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_help_CountryCode result = TLGen_help_CountryCode.constructor != constructor ? null : new TLGen_help_CountryCode();
        return TLdeserialize("help.countryCode", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "help.countryCode";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        country_code = stream.readString(exception);
        if (hasFlag(flags, FLAG_0)) {
            prefixes = Vector.deserializeString(stream, exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            patterns = Vector.deserializeString(stream, exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        stream.writeString(country_code);
        if (hasFlag(flags, FLAG_0)) {
            Vector.serializeString(stream, prefixes);
        }
        if (hasFlag(flags, FLAG_1)) {
            Vector.serializeString(stream, patterns);
        }
    }
}
