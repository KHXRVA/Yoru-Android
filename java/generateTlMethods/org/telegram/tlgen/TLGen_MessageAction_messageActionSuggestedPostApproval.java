// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.tl.TL_stars;

public final class TLGen_MessageAction_messageActionSuggestedPostApproval extends TLGen_MessageAction {
    public static final int constructor = 0xee7a1596;

    public boolean rejected;
    public boolean balance_too_low;
    public String reject_comment;
    public int schedule_date;
    public TL_stars.StarsAmount price;

    @Override
    public String getName() {
        return "messageActionSuggestedPostApproval";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        rejected = hasFlag(flags, FLAG_0);
        balance_too_low = hasFlag(flags, FLAG_1);
        if (hasFlag(flags, FLAG_2)) {
            reject_comment = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_3)) {
            schedule_date = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_4)) {
            price = TL_stars.StarsAmount.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, rejected);
        flags = setFlag(flags, FLAG_1, balance_too_low);
        flags = setFlag(flags, FLAG_2, reject_comment != null);
        flags = setFlag(flags, FLAG_4, price != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_2)) {
            stream.writeString(reject_comment);
        }
        if (hasFlag(flags, FLAG_3)) {
            stream.writeInt32(schedule_date);
        }
        if (hasFlag(flags, FLAG_4)) {
            price.serializeToStream(stream);
        }
    }
}
