// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_BusinessAwayMessageSchedule_businessAwayMessageScheduleCustom extends TLGen_BusinessAwayMessageSchedule {
    public static final int constructor = 0xcc4d9ecc;

    public int start_date;
    public int end_date;

    @Override
    public String getName() {
        return "businessAwayMessageScheduleCustom";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        start_date = stream.readInt32(exception);
        end_date = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(start_date);
        stream.writeInt32(end_date);
    }
}
