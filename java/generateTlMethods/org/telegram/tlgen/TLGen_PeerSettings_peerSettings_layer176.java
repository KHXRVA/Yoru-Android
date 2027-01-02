// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;

final class TLGen_PeerSettings_peerSettings_layer176 extends TLGen_PeerSettings_peerSettings {
    public static final int constructor = 0xa518110d;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        flags &= ~(FLAG_11 | FLAG_12 | FLAG_13 | FLAG_14 | FLAG_15 | FLAG_16 | FLAG_17 | FLAG_18 | FLAG_19 | FLAG_20 | FLAG_21);
        report_spam = hasFlag(flags, FLAG_0);
        add_contact = hasFlag(flags, FLAG_1);
        block_contact = hasFlag(flags, FLAG_2);
        share_contact = hasFlag(flags, FLAG_3);
        need_contacts_exception = hasFlag(flags, FLAG_4);
        report_geo = hasFlag(flags, FLAG_5);
        autoarchived = hasFlag(flags, FLAG_7);
        invite_members = hasFlag(flags, FLAG_8);
        request_chat_broadcast = hasFlag(flags, FLAG_10);
        if (hasFlag(flags, FLAG_6)) {
            geo_distance = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_9)) {
            request_chat_title = stream.readString(exception);
            request_chat_date = stream.readInt32(exception);
        }
    }
}
