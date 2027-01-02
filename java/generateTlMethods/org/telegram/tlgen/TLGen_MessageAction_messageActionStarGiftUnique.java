// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

public class TLGen_MessageAction_messageActionStarGiftUnique extends TLGen_MessageAction {
    public static final int constructor = 0x7e1c1187;

    public boolean upgrade;
    public boolean transferred;
    public boolean saved;
    public boolean refunded;
    public boolean prepaid_upgrade;
    public boolean assigned;
    public boolean from_offer;
    public boolean craft;
    public boolean name_hidden;
    public TL_stars.StarGift gift;
    public int can_export_at;
    public long transfer_stars;
    public TLGen_Peer from_id;
    public TLGen_Peer peer;
    public long saved_id;
    public TL_stars.StarsAmount resale_amount;
    public int can_transfer_at;
    public int can_resell_at;
    public long drop_original_details_stars;
    public int can_craft_at;
    public TLRPC.TL_textWithEntities message;

    @Override
    public String getName() {
        return "messageActionStarGiftUnique";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        upgrade = hasFlag(flags, FLAG_0);
        transferred = hasFlag(flags, FLAG_1);
        saved = hasFlag(flags, FLAG_2);
        refunded = hasFlag(flags, FLAG_5);
        prepaid_upgrade = hasFlag(flags, FLAG_11);
        assigned = hasFlag(flags, FLAG_13);
        from_offer = hasFlag(flags, FLAG_14);
        craft = hasFlag(flags, FLAG_16);
        name_hidden = hasFlag(flags, FLAG_17);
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
        if (hasFlag(flags, FLAG_8)) {
            resale_amount = TL_stars.StarsAmount.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_9)) {
            can_transfer_at = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_10)) {
            can_resell_at = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_12)) {
            drop_original_details_stars = stream.readInt64(exception);
        }
        if (hasFlag(flags, FLAG_15)) {
            can_craft_at = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_18)) {
            message = TLRPC.TL_textWithEntities.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, upgrade);
        flags = setFlag(flags, FLAG_1, transferred);
        flags = setFlag(flags, FLAG_2, saved);
        flags = setFlag(flags, FLAG_5, refunded);
        flags = setFlag(flags, FLAG_11, prepaid_upgrade);
        flags = setFlag(flags, FLAG_13, assigned);
        flags = setFlag(flags, FLAG_14, from_offer);
        flags = setFlag(flags, FLAG_16, craft);
        flags = setFlag(flags, FLAG_17, name_hidden);
        flags = setFlag(flags, FLAG_6, from_id != null);
        flags = setFlag(flags, FLAG_7, peer != null);
        flags = setFlag(flags, FLAG_8, resale_amount != null);
        flags = setFlag(flags, FLAG_18, message != null);
        stream.writeInt32(flags);
        gift.serializeToStream(stream);
        if (hasFlag(flags, FLAG_3)) {
            stream.writeInt32(can_export_at);
        }
        if (hasFlag(flags, FLAG_4)) {
            stream.writeInt64(transfer_stars);
        }
        if (hasFlag(flags, FLAG_6)) {
            from_id.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_7)) {
            peer.serializeToStream(stream);
            stream.writeInt64(saved_id);
        }
        if (hasFlag(flags, FLAG_8)) {
            resale_amount.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_9)) {
            stream.writeInt32(can_transfer_at);
        }
        if (hasFlag(flags, FLAG_10)) {
            stream.writeInt32(can_resell_at);
        }
        if (hasFlag(flags, FLAG_12)) {
            stream.writeInt64(drop_original_details_stars);
        }
        if (hasFlag(flags, FLAG_15)) {
            stream.writeInt32(can_craft_at);
        }
        if (hasFlag(flags, FLAG_18)) {
            message.serializeToStream(stream);
        }
    }
}
