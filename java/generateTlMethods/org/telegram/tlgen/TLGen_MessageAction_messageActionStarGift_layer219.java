// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

final class TLGen_MessageAction_messageActionStarGift_layer219 extends TLGen_MessageAction_messageActionStarGift {
    public static final int constructor = 0xdb596550;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        flags &= ~FLAG_19;
        name_hidden = hasFlag(flags, FLAG_0);
        saved = hasFlag(flags, FLAG_2);
        converted = hasFlag(flags, FLAG_3);
        upgraded = hasFlag(flags, FLAG_5);
        refunded = hasFlag(flags, FLAG_9);
        can_upgrade = hasFlag(flags, FLAG_10);
        prepaid_upgrade = hasFlag(flags, FLAG_13);
        upgrade_separate = hasFlag(flags, FLAG_16);
        auction_acquired = hasFlag(flags, FLAG_17);
        gift = TL_stars.StarGift.TLdeserialize(stream, stream.readInt32(exception), exception);
        if (hasFlag(flags, FLAG_1)) {
            message = TLRPC.TL_textWithEntities.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_4)) {
            convert_stars = stream.readInt64(exception);
        }
        if (hasFlag(flags, FLAG_5)) {
            upgrade_msg_id = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_8)) {
            upgrade_stars = stream.readInt64(exception);
        }
        if (hasFlag(flags, FLAG_11)) {
            from_id = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_12)) {
            peer = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
            saved_id = stream.readInt64(exception);
        }
        if (hasFlag(flags, FLAG_14)) {
            prepaid_upgrade_hash = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_15)) {
            gift_msg_id = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_18)) {
            to_id = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }
}
