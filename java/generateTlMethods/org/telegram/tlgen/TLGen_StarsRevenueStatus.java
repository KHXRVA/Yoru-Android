// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;

public final class TLGen_StarsRevenueStatus extends TLObject {
    public static final int constructor = 0xfebe5491;

    private int flags;
    public boolean withdrawal_enabled;
    public TL_stars.StarsAmount current_balance = new TL_stars.TL_starsAmount();
    public TL_stars.StarsAmount available_balance = new TL_stars.TL_starsAmount();
    public TL_stars.StarsAmount overall_revenue = new TL_stars.TL_starsAmount();
    public int next_withdrawal_at;

    public static TLGen_StarsRevenueStatus TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_StarsRevenueStatus result = TLGen_StarsRevenueStatus.constructor != constructor ? null : new TLGen_StarsRevenueStatus();
        return TLdeserialize("starsRevenueStatus", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "starsRevenueStatus";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        withdrawal_enabled = hasFlag(flags, FLAG_0);
        current_balance = TL_stars.StarsAmount.TLdeserialize(stream, stream.readInt32(exception), exception);
        available_balance = TL_stars.StarsAmount.TLdeserialize(stream, stream.readInt32(exception), exception);
        overall_revenue = TL_stars.StarsAmount.TLdeserialize(stream, stream.readInt32(exception), exception);
        if (hasFlag(flags, FLAG_1)) {
            next_withdrawal_at = stream.readInt32(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, withdrawal_enabled);
        stream.writeInt32(flags);
        current_balance.serializeToStream(stream);
        available_balance.serializeToStream(stream);
        overall_revenue.serializeToStream(stream);
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt32(next_withdrawal_at);
        }
    }
}
