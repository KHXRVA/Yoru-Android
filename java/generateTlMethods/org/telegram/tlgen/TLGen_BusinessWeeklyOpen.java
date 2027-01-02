// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_BusinessWeeklyOpen extends TLObject {
    public static final int constructor = 0x120b1ab9;

    public int start_minute;
    public int end_minute;

    public static TLGen_BusinessWeeklyOpen TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_BusinessWeeklyOpen result = TLGen_BusinessWeeklyOpen.constructor != constructor ? null : new TLGen_BusinessWeeklyOpen();
        return TLdeserialize("businessWeeklyOpen", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "businessWeeklyOpen";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        start_minute = stream.readInt32(exception);
        end_minute = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(start_minute);
        stream.writeInt32(end_minute);
    }
}
