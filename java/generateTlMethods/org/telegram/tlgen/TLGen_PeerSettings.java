// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_PeerSettings extends TLObject {
    public int flags;
    public boolean report_spam;
    public boolean add_contact;
    public boolean block_contact;
    public boolean share_contact;
    public boolean need_contacts_exception;
    public boolean report_geo;
    public boolean autoarchived;
    public boolean invite_members;
    public boolean request_chat_broadcast;
    public boolean business_bot_paused;
    public boolean business_bot_can_reply;
    public boolean spam;
    public int geo_distance;
    public String request_chat_title;
    public int request_chat_date;
    public long business_bot_id;
    public String business_bot_manage_url;
    public long charge_paid_message_stars;
    public String registration_month;
    public String phone_country;
    public int name_change_date;
    public int photo_change_date;
    public long bot_inviter_id;
    public long bot_owner_id;

    public static TLGen_PeerSettings TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("PeerSettings", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_PeerSettings fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_PeerSettings_peerSettings.constructor:
                return new TLGen_PeerSettings_peerSettings();
            case TLGen_PeerSettings_peerSettings_layer233.constructor:
                return new TLGen_PeerSettings_peerSettings_layer233();
            case TLGen_PeerSettings_peerSettings_layer199.constructor:
                return new TLGen_PeerSettings_peerSettings_layer199();
            case TLGen_PeerSettings_peerSettings_layer176.constructor:
                return new TLGen_PeerSettings_peerSettings_layer176();
        }
        return null;
    }
}
