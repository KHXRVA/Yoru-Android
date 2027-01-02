// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stars;

public class TLGen_SavedStarGift_savedStarGift extends TLGen_SavedStarGift {
    public static final int constructor = 0x41df43fc;

    @Override
    public String getName() {
        return "savedStarGift";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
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
        if (hasFlag(flags, FLAG_20)) {
            can_craft_at = stream.readInt32(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, name_hidden);
        flags = setFlag(flags, FLAG_5, unsaved);
        flags = setFlag(flags, FLAG_9, refunded);
        flags = setFlag(flags, FLAG_10, can_upgrade);
        flags = setFlag(flags, FLAG_12, pinned_to_top);
        flags = setFlag(flags, FLAG_17, upgrade_separate);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_1)) {
            from_id.serializeToStream(stream);
        }
        stream.writeInt32(date);
        gift.serializeToStream(stream);
        if (hasFlag(flags, FLAG_2)) {
            message.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_3)) {
            stream.writeInt32(msg_id);
        }
        if (hasFlag(flags, FLAG_11)) {
            stream.writeInt64(saved_id);
        }
        if (hasFlag(flags, FLAG_4)) {
            stream.writeInt64(convert_stars);
        }
        if (hasFlag(flags, FLAG_6)) {
            stream.writeInt64(upgrade_stars);
        }
        if (hasFlag(flags, FLAG_7)) {
            stream.writeInt32(can_export_at);
        }
        if (hasFlag(flags, FLAG_8)) {
            stream.writeInt64(transfer_stars);
        }
        if (hasFlag(flags, FLAG_13)) {
            stream.writeInt32(can_transfer_at);
        }
        if (hasFlag(flags, FLAG_14)) {
            stream.writeInt32(can_resell_at);
        }
        if (hasFlag(flags, FLAG_15)) {
            Vector.serializeInt(stream, collection_id);
        }
        if (hasFlag(flags, FLAG_16)) {
            stream.writeString(prepaid_upgrade_hash);
        }
        if (hasFlag(flags, FLAG_18)) {
            stream.writeInt64(drop_original_details_stars);
        }
        if (hasFlag(flags, FLAG_19)) {
            stream.writeInt32(gift_num);
        }
        if (hasFlag(flags, FLAG_20)) {
            stream.writeInt32(can_craft_at);
        }
    }
}
