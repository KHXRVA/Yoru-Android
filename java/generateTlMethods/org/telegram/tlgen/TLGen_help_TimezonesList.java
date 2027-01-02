// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

import java.util.ArrayList;

public abstract class TLGen_help_TimezonesList extends TLObject {
    public ArrayList<TLGen_Timezone> timezones = new ArrayList<>();
    public int hash;

    public static TLGen_help_TimezonesList TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("help.TimezonesList", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_help_TimezonesList fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_help_TimezonesList_timezonesList.constructor:
                return new TLGen_help_TimezonesList_timezonesList();
            case TLGen_help_TimezonesList_timezonesListNotModified.constructor:
                return new TLGen_help_TimezonesList_timezonesListNotModified();
        }
        return null;
    }
}
