// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;

final class TLGen_GlobalPrivacySettings_globalPrivacySettings_layer200 extends TLGen_GlobalPrivacySettings_globalPrivacySettings {
    public static final int constructor = 0xc9d8df1c;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        flags &= ~(FLAG_6 | FLAG_7);
        archive_and_mute_new_noncontact_peers = hasFlag(flags, FLAG_0);
        keep_archived_unmuted = hasFlag(flags, FLAG_1);
        keep_archived_folders = hasFlag(flags, FLAG_2);
        hide_read_marks = hasFlag(flags, FLAG_3);
        new_noncontact_peers_require_premium = hasFlag(flags, FLAG_4);
        if (hasFlag(flags, FLAG_5)) {
            noncontact_peers_paid_stars = stream.readInt64(exception);
        }
    }
}
