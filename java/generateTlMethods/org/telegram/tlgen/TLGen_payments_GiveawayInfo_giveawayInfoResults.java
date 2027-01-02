// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public class TLGen_payments_GiveawayInfo_giveawayInfoResults extends TLGen_payments_GiveawayInfo {
    public static final int constructor = 0xe175e66f;

    public int flags;
    public boolean winner;
    public boolean refunded;
    public int start_date;
    public String gift_code_slug;
    public long stars_prize;
    public int finish_date;
    public int winners_count;
    public int activated_count;

    @Override
    public String getName() {
        return "payments.giveawayInfoResults";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        winner = hasFlag(flags, FLAG_0);
        refunded = hasFlag(flags, FLAG_1);
        start_date = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_3)) {
            gift_code_slug = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_4)) {
            stars_prize = stream.readInt64(exception);
        }
        finish_date = stream.readInt32(exception);
        winners_count = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_2)) {
            activated_count = stream.readInt32(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, winner);
        flags = setFlag(flags, FLAG_1, refunded);
        stream.writeInt32(flags);
        stream.writeInt32(start_date);
        if (hasFlag(flags, FLAG_3)) {
            stream.writeString(gift_code_slug);
        }
        if (hasFlag(flags, FLAG_4)) {
            stream.writeInt64(stars_prize);
        }
        stream.writeInt32(finish_date);
        stream.writeInt32(winners_count);
        if (hasFlag(flags, FLAG_2)) {
            stream.writeInt32(activated_count);
        }
    }
}
