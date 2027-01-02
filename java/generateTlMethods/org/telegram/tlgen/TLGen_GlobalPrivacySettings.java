// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_GlobalPrivacySettings extends TLObject {
    public int flags;
    public boolean archive_and_mute_new_noncontact_peers;
    public boolean keep_archived_unmuted;
    public boolean keep_archived_folders;
    public boolean hide_read_marks;
    public boolean new_noncontact_peers_require_premium;
    public boolean display_gifts_button;
    public long noncontact_peers_paid_stars;
    public TLGen_DisallowedGiftsSettings disallowed_stargifts;

    public static TLGen_GlobalPrivacySettings TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("GlobalPrivacySettings", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_GlobalPrivacySettings fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_GlobalPrivacySettings_globalPrivacySettings.constructor:
                return new TLGen_GlobalPrivacySettings_globalPrivacySettings();
            case TLGen_GlobalPrivacySettings_globalPrivacySettings_layer200.constructor:
                return new TLGen_GlobalPrivacySettings_globalPrivacySettings_layer200();
        }
        return null;
    }
}
