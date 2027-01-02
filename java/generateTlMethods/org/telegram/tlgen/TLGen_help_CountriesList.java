// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_help_CountriesList extends TLObject {
    public static TLGen_help_CountriesList TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("help.CountriesList", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_help_CountriesList fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_help_CountriesList_countriesList.constructor:
                return new TLGen_help_CountriesList_countriesList();
            case TLGen_help_CountriesList_countriesListNotModified.constructor:
                return new TLGen_help_CountriesList_countriesListNotModified();
        }
        return null;
    }
}
