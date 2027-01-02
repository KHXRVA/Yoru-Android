// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_BusinessWorkHours extends TLObject {
    public static final int constructor = 0x8c92b098;

    private int flags;
    public boolean open_now;
    public String timezone_id;
    public ArrayList<TLGen_BusinessWeeklyOpen> weekly_open = new ArrayList<>();

    public static TLGen_BusinessWorkHours TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_BusinessWorkHours result = TLGen_BusinessWorkHours.constructor != constructor ? null : new TLGen_BusinessWorkHours();
        return TLdeserialize("businessWorkHours", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "businessWorkHours";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        open_now = hasFlag(flags, FLAG_0);
        timezone_id = stream.readString(exception);
        weekly_open = Vector.deserialize(stream, TLGen_BusinessWeeklyOpen::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, open_now);
        stream.writeInt32(flags);
        stream.writeString(timezone_id);
        Vector.serialize(stream, weekly_open);
    }
}
