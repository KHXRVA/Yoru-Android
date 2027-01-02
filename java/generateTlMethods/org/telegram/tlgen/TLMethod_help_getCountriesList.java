// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_help_getCountriesList extends TLMethod<TLGen_help_CountriesList> {
    public static final int constructor = 0x735787a8;

    public String lang_code;
    public int hash;

    @Override
    public String getName() {
        return "help.getCountriesList";
    }

    @Override
    public TLGen_help_CountriesList deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_help_CountriesList.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(lang_code);
        stream.writeInt32(hash);
    }
}
