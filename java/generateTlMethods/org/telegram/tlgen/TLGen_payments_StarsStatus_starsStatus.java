// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stars;

public class TLGen_payments_StarsStatus_starsStatus extends TLGen_payments_StarsStatus {
    public static final int constructor = 0x6c9ce8ed;

    @Override
    public String getName() {
        return "payments.starsStatus";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        balance = TL_stars.StarsAmount.TLdeserialize(stream, stream.readInt32(exception), exception);
        if (hasFlag(flags, FLAG_1)) {
            subscriptions = Vector.deserialize(stream, TLGen_StarsSubscription::TLdeserialize, exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            subscriptions_next_offset = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_4)) {
            subscriptions_missing_balance = stream.readInt64(exception);
        }
        if (hasFlag(flags, FLAG_3)) {
            history = Vector.deserialize(stream, TL_stars.StarsTransaction::TLdeserialize, exception);
        }
        if (hasFlag(flags, FLAG_0)) {
            next_offset = stream.readString(exception);
        }
        chats = Vector.deserialize(stream, TLGen_Chat::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        balance.serializeToStream(stream);
        if (hasFlag(flags, FLAG_1)) {
            Vector.serialize(stream, subscriptions);
        }
        if (hasFlag(flags, FLAG_2)) {
            stream.writeString(subscriptions_next_offset);
        }
        if (hasFlag(flags, FLAG_4)) {
            stream.writeInt64(subscriptions_missing_balance);
        }
        if (hasFlag(flags, FLAG_3)) {
            Vector.serialize(stream, history);
        }
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(next_offset);
        }
        Vector.serialize(stream, chats);
        Vector.serialize(stream, users);
    }
}
