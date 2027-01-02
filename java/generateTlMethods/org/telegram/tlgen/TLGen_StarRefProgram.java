// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;

public final class TLGen_StarRefProgram extends TLObject {
    public static final int constructor = 0xdd0c66f2;

    public int flags;
    public long bot_id;
    public int commission_permille;
    public int duration_months;
    public int end_date;
    public TL_stars.StarsAmount daily_revenue_per_user = TL_stars.StarsAmount.ofStars(0);

    public static TLGen_StarRefProgram TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_StarRefProgram result = TLGen_StarRefProgram.constructor != constructor ? null : new TLGen_StarRefProgram();
        return TLdeserialize("starRefProgram", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "starRefProgram";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        bot_id = stream.readInt64(exception);
        commission_permille = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_0)) {
            duration_months = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            end_date = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            daily_revenue_per_user = TL_stars.StarsAmount.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        stream.writeInt64(bot_id);
        stream.writeInt32(commission_permille);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt32(duration_months);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt32(end_date);
        }
        if (hasFlag(flags, FLAG_2)) {
            daily_revenue_per_user.serializeToStream(stream);
        }
    }
}
