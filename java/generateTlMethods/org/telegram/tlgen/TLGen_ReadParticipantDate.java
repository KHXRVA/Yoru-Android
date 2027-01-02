// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_ReadParticipantDate extends TLObject {
    public static final int constructor = 0x4a4ff172;

    public long user_id;
    public int date;

    public static TLGen_ReadParticipantDate TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_ReadParticipantDate result = TLGen_ReadParticipantDate.constructor != constructor ? null : new TLGen_ReadParticipantDate();
        return TLdeserialize("readParticipantDate", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "readParticipantDate";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        user_id = stream.readInt64(exception);
        date = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(user_id);
        stream.writeInt32(date);
    }
}
