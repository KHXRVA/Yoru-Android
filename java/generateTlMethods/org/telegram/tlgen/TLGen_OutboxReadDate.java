// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_OutboxReadDate extends TLObject {
    public static final int constructor = 0x3bb842ac;

    public int date;

    public static TLGen_OutboxReadDate TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_OutboxReadDate result = TLGen_OutboxReadDate.constructor != constructor ? null : new TLGen_OutboxReadDate();
        return TLdeserialize("outboxReadDate", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "outboxReadDate";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        date = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(date);
    }
}
