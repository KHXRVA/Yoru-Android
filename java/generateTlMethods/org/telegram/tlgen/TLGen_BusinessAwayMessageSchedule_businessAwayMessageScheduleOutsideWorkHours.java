// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_BusinessAwayMessageSchedule_businessAwayMessageScheduleOutsideWorkHours extends TLGen_BusinessAwayMessageSchedule {
    public static final int constructor = 0xc3f2f501;

    @Override
    public String getName() {
        return "businessAwayMessageScheduleOutsideWorkHours";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
