// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.tl.TL_stars;

final class TLGen_MessageAction_messageActionStarGiftUnique_layer202 extends TLGen_MessageAction_messageActionStarGiftUnique {
    public static final int constructor = 0xacdfcb81;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        flags &= ~(FLAG_8 | FLAG_9 | FLAG_10 | FLAG_11 | FLAG_12 | FLAG_13 | FLAG_14 | FLAG_15 | FLAG_16 | FLAG_17 | FLAG_18);
        upgrade = hasFlag(flags, FLAG_0);
        transferred = hasFlag(flags, FLAG_1);
        saved = hasFlag(flags, FLAG_2);
        refunded = hasFlag(flags, FLAG_5);
        gift = TL_stars.StarGift.TLdeserialize(stream, stream.readInt32(exception), exception);
        if (hasFlag(flags, FLAG_3)) {
            can_export_at = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_4)) {
            transfer_stars = stream.readInt64(exception);
        }
        if (hasFlag(flags, FLAG_6)) {
            from_id = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_7)) {
            peer = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
            saved_id = stream.readInt64(exception);
        }
    }
}
