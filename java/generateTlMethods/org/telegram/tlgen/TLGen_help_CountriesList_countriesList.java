// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_help_CountriesList_countriesList extends TLGen_help_CountriesList {
    public static final int constructor = 0x87d0759e;

    public ArrayList<TLGen_help_Country> countries = new ArrayList<>();
    public int hash;

    @Override
    public String getName() {
        return "help.countriesList";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        countries = Vector.deserialize(stream, TLGen_help_Country::TLdeserialize, exception);
        hash = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, countries);
        stream.writeInt32(hash);
    }
}
