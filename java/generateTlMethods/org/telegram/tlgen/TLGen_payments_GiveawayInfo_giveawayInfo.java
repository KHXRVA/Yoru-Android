// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_payments_GiveawayInfo_giveawayInfo extends TLGen_payments_GiveawayInfo {
    public static final int constructor = 0x4367daa0;

    private int flags;
    public boolean participating;
    public boolean preparing_results;
    public int start_date;
    public int joined_too_early_date;
    public long admin_disallowed_chat_id;
    public String disallowed_country;

    @Override
    public String getName() {
        return "payments.giveawayInfo";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        participating = hasFlag(flags, FLAG_0);
        preparing_results = hasFlag(flags, FLAG_3);
        start_date = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_1)) {
            joined_too_early_date = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            admin_disallowed_chat_id = stream.readInt64(exception);
        }
        if (hasFlag(flags, FLAG_4)) {
            disallowed_country = stream.readString(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, participating);
        flags = setFlag(flags, FLAG_3, preparing_results);
        stream.writeInt32(flags);
        stream.writeInt32(start_date);
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt32(joined_too_early_date);
        }
        if (hasFlag(flags, FLAG_2)) {
            stream.writeInt64(admin_disallowed_chat_id);
        }
        if (hasFlag(flags, FLAG_4)) {
            stream.writeString(disallowed_country);
        }
    }
}
