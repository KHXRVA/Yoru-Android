// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public class TLGen_PeerSettings_peerSettings extends TLGen_PeerSettings {
    public static final int constructor = 0x2441c84b;

    @Override
    public String getName() {
        return "peerSettings";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        report_spam = hasFlag(flags, FLAG_0);
        add_contact = hasFlag(flags, FLAG_1);
        block_contact = hasFlag(flags, FLAG_2);
        share_contact = hasFlag(flags, FLAG_3);
        need_contacts_exception = hasFlag(flags, FLAG_4);
        report_geo = hasFlag(flags, FLAG_5);
        autoarchived = hasFlag(flags, FLAG_7);
        invite_members = hasFlag(flags, FLAG_8);
        request_chat_broadcast = hasFlag(flags, FLAG_10);
        business_bot_paused = hasFlag(flags, FLAG_11);
        business_bot_can_reply = hasFlag(flags, FLAG_12);
        spam = hasFlag(flags, FLAG_21);
        if (hasFlag(flags, FLAG_6)) {
            geo_distance = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_9)) {
            request_chat_title = stream.readString(exception);
            request_chat_date = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_13)) {
            business_bot_id = stream.readInt64(exception);
            business_bot_manage_url = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_14)) {
            charge_paid_message_stars = stream.readInt64(exception);
        }
        if (hasFlag(flags, FLAG_15)) {
            registration_month = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_16)) {
            phone_country = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_17)) {
            name_change_date = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_18)) {
            photo_change_date = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_19)) {
            bot_inviter_id = stream.readInt64(exception);
        }
        if (hasFlag(flags, FLAG_20)) {
            bot_owner_id = stream.readInt64(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, report_spam);
        flags = setFlag(flags, FLAG_1, add_contact);
        flags = setFlag(flags, FLAG_2, block_contact);
        flags = setFlag(flags, FLAG_3, share_contact);
        flags = setFlag(flags, FLAG_4, need_contacts_exception);
        flags = setFlag(flags, FLAG_5, report_geo);
        flags = setFlag(flags, FLAG_7, autoarchived);
        flags = setFlag(flags, FLAG_8, invite_members);
        flags = setFlag(flags, FLAG_10, request_chat_broadcast);
        flags = setFlag(flags, FLAG_11, business_bot_paused);
        flags = setFlag(flags, FLAG_12, business_bot_can_reply);
        flags = setFlag(flags, FLAG_21, spam);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_6)) {
            stream.writeInt32(geo_distance);
        }
        if (hasFlag(flags, FLAG_9)) {
            stream.writeString(request_chat_title);
            stream.writeInt32(request_chat_date);
        }
        if (hasFlag(flags, FLAG_13)) {
            stream.writeInt64(business_bot_id);
            stream.writeString(business_bot_manage_url);
        }
        if (hasFlag(flags, FLAG_14)) {
            stream.writeInt64(charge_paid_message_stars);
        }
        if (hasFlag(flags, FLAG_15)) {
            stream.writeString(registration_month);
        }
        if (hasFlag(flags, FLAG_16)) {
            stream.writeString(phone_country);
        }
        if (hasFlag(flags, FLAG_17)) {
            stream.writeInt32(name_change_date);
        }
        if (hasFlag(flags, FLAG_18)) {
            stream.writeInt32(photo_change_date);
        }
        if (hasFlag(flags, FLAG_19)) {
            stream.writeInt64(bot_inviter_id);
        }
        if (hasFlag(flags, FLAG_20)) {
            stream.writeInt64(bot_owner_id);
        }
    }
}
