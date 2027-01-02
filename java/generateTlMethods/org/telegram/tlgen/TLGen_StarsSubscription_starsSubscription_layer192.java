// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;

final class TLGen_StarsSubscription_starsSubscription_layer192 extends TLGen_StarsSubscription_starsSubscription {
    public static final int constructor = 0x538ecf18;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        flags &= ~(FLAG_4 | FLAG_5 | FLAG_6 | FLAG_7);
        canceled = hasFlag(flags, FLAG_0);
        can_refulfill = hasFlag(flags, FLAG_1);
        missing_balance = hasFlag(flags, FLAG_2);
        id = stream.readString(exception);
        peer = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        until_date = stream.readInt32(exception);
        pricing = TLGen_StarsSubscriptionPricing.TLdeserialize(stream, stream.readInt32(exception), exception);
        if (hasFlag(flags, FLAG_3)) {
            chat_invite_hash = stream.readString(exception);
        }
    }
}
