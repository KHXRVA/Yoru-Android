// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;

final class TLGen_PeerSettings_peerSettings_layer233 extends TLGen_PeerSettings_peerSettings {
    public static final int constructor = 0xf47741f7;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        flags &= ~(FLAG_19 | FLAG_20 | FLAG_21);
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
    }
}
