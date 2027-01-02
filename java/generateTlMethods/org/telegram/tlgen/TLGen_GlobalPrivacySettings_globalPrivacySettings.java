// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public class TLGen_GlobalPrivacySettings_globalPrivacySettings extends TLGen_GlobalPrivacySettings {
    public static final int constructor = 0xfe41b34f;

    @Override
    public String getName() {
        return "globalPrivacySettings";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        archive_and_mute_new_noncontact_peers = hasFlag(flags, FLAG_0);
        keep_archived_unmuted = hasFlag(flags, FLAG_1);
        keep_archived_folders = hasFlag(flags, FLAG_2);
        hide_read_marks = hasFlag(flags, FLAG_3);
        new_noncontact_peers_require_premium = hasFlag(flags, FLAG_4);
        display_gifts_button = hasFlag(flags, FLAG_7);
        if (hasFlag(flags, FLAG_5)) {
            noncontact_peers_paid_stars = stream.readInt64(exception);
        }
        if (hasFlag(flags, FLAG_6)) {
            disallowed_stargifts = TLGen_DisallowedGiftsSettings.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, archive_and_mute_new_noncontact_peers);
        flags = setFlag(flags, FLAG_1, keep_archived_unmuted);
        flags = setFlag(flags, FLAG_2, keep_archived_folders);
        flags = setFlag(flags, FLAG_3, hide_read_marks);
        flags = setFlag(flags, FLAG_4, new_noncontact_peers_require_premium);
        flags = setFlag(flags, FLAG_7, display_gifts_button);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_5)) {
            stream.writeInt64(noncontact_peers_paid_stars);
        }
        if (hasFlag(flags, FLAG_6)) {
            disallowed_stargifts.serializeToStream(stream);
        }
    }
}
