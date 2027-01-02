// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

public class TLGen_MessageAction_messageActionStarGift extends TLGen_MessageAction {
    public static final int constructor = 0xea2c31d3;

    public boolean name_hidden;
    public boolean saved;
    public boolean converted;
    public boolean upgraded;
    public boolean refunded;
    public boolean can_upgrade;
    public boolean prepaid_upgrade;
    public boolean upgrade_separate;
    public boolean auction_acquired;
    public TL_stars.StarGift gift;
    public TLRPC.TL_textWithEntities message;
    public long convert_stars;
    public int upgrade_msg_id;
    public long upgrade_stars;
    public TLGen_Peer from_id;
    public TLGen_Peer peer;
    public long saved_id;
    public String prepaid_upgrade_hash;
    public int gift_msg_id;
    public TLGen_Peer to_id;
    public int gift_num;
    public boolean forceIn;

    @Override
    public String getName() {
        return "messageActionStarGift";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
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
        if (hasFlag(flags, FLAG_19)) {
            gift_num = stream.readInt32(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, name_hidden);
        flags = setFlag(flags, FLAG_2, saved);
        flags = setFlag(flags, FLAG_3, converted);
        flags = setFlag(flags, FLAG_5, upgraded);
        flags = setFlag(flags, FLAG_9, refunded);
        flags = setFlag(flags, FLAG_10, can_upgrade);
        flags = setFlag(flags, FLAG_13, prepaid_upgrade);
        flags = setFlag(flags, FLAG_16, upgrade_separate);
        flags = setFlag(flags, FLAG_17, auction_acquired);
        flags = setFlag(flags, FLAG_18, to_id != null);
        stream.writeInt32(flags);
        gift.serializeToStream(stream);
        if (hasFlag(flags, FLAG_1)) {
            message.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_4)) {
            stream.writeInt64(convert_stars);
        }
        if (hasFlag(flags, FLAG_5)) {
            stream.writeInt32(upgrade_msg_id);
        }
        if (hasFlag(flags, FLAG_8)) {
            stream.writeInt64(upgrade_stars);
        }
        if (hasFlag(flags, FLAG_11)) {
            from_id.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_12)) {
            peer.serializeToStream(stream);
            stream.writeInt64(saved_id);
        }
        if (hasFlag(flags, FLAG_14)) {
            stream.writeString(prepaid_upgrade_hash);
        }
        if (hasFlag(flags, FLAG_15)) {
            stream.writeInt32(gift_msg_id);
        }
        if (hasFlag(flags, FLAG_18)) {
            to_id.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_19)) {
            stream.writeInt32(gift_num);
        }
    }
}
