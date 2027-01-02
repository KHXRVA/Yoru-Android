// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stars;

final class TLGen_SavedStarGift_savedStarGift_layer221 extends TLGen_SavedStarGift_savedStarGift {
    public static final int constructor = 0xead6805e;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        flags &= ~FLAG_20;
        name_hidden = hasFlag(flags, FLAG_0);
        unsaved = hasFlag(flags, FLAG_5);
        refunded = hasFlag(flags, FLAG_9);
        can_upgrade = hasFlag(flags, FLAG_10);
        pinned_to_top = hasFlag(flags, FLAG_12);
        upgrade_separate = hasFlag(flags, FLAG_17);
        if (hasFlag(flags, FLAG_1)) {
            from_id = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        date = stream.readInt32(exception);
        gift = TL_stars.StarGift.TLdeserialize(stream, stream.readInt32(exception), exception);
        if (hasFlag(flags, FLAG_2)) {
            message = TLRPC.TL_textWithEntities.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_3)) {
            msg_id = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_11)) {
            saved_id = stream.readInt64(exception);
        }
        if (hasFlag(flags, FLAG_4)) {
            convert_stars = stream.readInt64(exception);
        }
        if (hasFlag(flags, FLAG_6)) {
            upgrade_stars = stream.readInt64(exception);
        }
        if (hasFlag(flags, FLAG_7)) {
            can_export_at = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_8)) {
            transfer_stars = stream.readInt64(exception);
        }
        if (hasFlag(flags, FLAG_13)) {
            can_transfer_at = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_14)) {
            can_resell_at = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_15)) {
            collection_id = Vector.deserializeInt(stream, exception);
        }
        if (hasFlag(flags, FLAG_16)) {
            prepaid_upgrade_hash = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_18)) {
            drop_original_details_stars = stream.readInt64(exception);
        }
        if (hasFlag(flags, FLAG_19)) {
            gift_num = stream.readInt32(exception);
        }
    }
}
