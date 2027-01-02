// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_help_CountriesList_countriesListNotModified extends TLGen_help_CountriesList {
    public static final int constructor = 0x93cc1f32;

    @Override
    public String getName() {
        return "help.countriesListNotModified";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
