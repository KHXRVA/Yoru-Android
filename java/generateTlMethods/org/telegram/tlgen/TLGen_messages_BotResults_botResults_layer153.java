// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.Vector;

final class TLGen_messages_BotResults_botResults_layer153 extends TLGen_messages_BotResults_botResults {
    public static final int constructor = 0x947ca848;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        flags &= ~FLAG_3;
        gallery = hasFlag(flags, FLAG_0);
        query_id = stream.readInt64(exception);
        if (hasFlag(flags, FLAG_1)) {
            next_offset = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            switch_pm = TLGen_InlineBotSwitchPM.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        results = Vector.deserialize(stream, TLGen_BotInlineResult::TLdeserialize, exception);
        cache_time = stream.readInt32(exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }
}
