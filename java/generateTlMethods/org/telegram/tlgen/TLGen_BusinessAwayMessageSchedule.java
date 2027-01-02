// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_BusinessAwayMessageSchedule extends TLObject {
    public static TLGen_BusinessAwayMessageSchedule TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("BusinessAwayMessageSchedule", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_BusinessAwayMessageSchedule fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_BusinessAwayMessageSchedule_businessAwayMessageScheduleAlways.constructor:
                return new TLGen_BusinessAwayMessageSchedule_businessAwayMessageScheduleAlways();
            case TLGen_BusinessAwayMessageSchedule_businessAwayMessageScheduleCustom.constructor:
                return new TLGen_BusinessAwayMessageSchedule_businessAwayMessageScheduleCustom();
            case TLGen_BusinessAwayMessageSchedule_businessAwayMessageScheduleOutsideWorkHours.constructor:
                return new TLGen_BusinessAwayMessageSchedule_businessAwayMessageScheduleOutsideWorkHours();
        }
        return null;
    }
}
