// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

import java.util.ArrayList;

public abstract class TLGen_User extends TLObject {
    public int flags;
    public int flags2;
    public boolean self;
    public boolean contact;
    public boolean mutual_contact;
    public boolean deleted;
    public boolean bot;
    public boolean bot_chat_history;
    public boolean bot_nochats;
    public boolean verified;
    public boolean min;
    public boolean bot_inline_geo;
    public boolean support;
    public boolean scam;
    public boolean apply_min_photo;
    public boolean fake;
    public boolean bot_attach_menu;
    public boolean premium;
    public boolean bot_can_edit;
    public boolean close_friend;
    public boolean stories_hidden;
    public boolean stories_unavailable;
    public boolean contact_require_premium;
    public boolean bot_business;
    public boolean bot_has_main_app;
    public boolean bot_forum_view;
    public boolean bot_forum_can_manage_topics;
    public boolean bot_can_manage_bots;
    public boolean bot_guard;
    public boolean bot_forum_sidebar;
    public long id;
    public long access_hash;
    public String first_name;
    public String last_name;
    public String username;
    public String phone;
    public TLRPC.UserProfilePhoto photo;
    public TLGen_UserStatus status;
    public int bot_info_version;
    public ArrayList<TLGen_RestrictionReason> restriction_reason = new ArrayList<>();
    public String bot_inline_placeholder;
    public TLRPC.EmojiStatus emoji_status;
    public ArrayList<TLGen_Username> usernames = new ArrayList<>();
    public TLGen_RecentStory stories_max_id;
    public TLRPC.PeerColor color;
    public TLRPC.PeerColor profile_color;
    public int bot_active_users;
    public long bot_verification_icon;
    public long send_paid_messages_stars;
    public long linked_community_id;
    public boolean bot_menu_webview;
    public long fromMessageDialogId;
    public int fromMessageId;

    public static TLGen_User TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("User", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_User fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_User_user.constructor:
                return new TLGen_User_user();
            case TLGen_User_user_layer227.constructor:
                return new TLGen_User_user_layer227();
            case TLGen_User_user_layer159.constructor:
                return new TLGen_User_user_layer159();
            case TLGen_User_user_layer147.constructor:
                return new TLGen_User_user_layer147();
            case TLGen_User_user_layer144.constructor:
                return new TLGen_User_user_layer144();
            case TLGen_User_user_layer132.constructor:
                return new TLGen_User_user_layer132();
            case TLRPC.TL_user_layer216.constructor:
                return new TLRPC.TL_user_layer216();
            case TLRPC.TL_user_layer199.constructor:
                return new TLRPC.TL_user_layer199();
            case TLRPC.TL_user_layer195.constructor:
                return new TLRPC.TL_user_layer195();
            case TLRPC.TL_user_layer185.constructor:
                return new TLRPC.TL_user_layer185();
            case TLRPC.TL_user_layer184.constructor:
                return new TLRPC.TL_user_layer184();
            case TLRPC.TL_user_layer166.constructor:
                return new TLRPC.TL_user_layer166();
            case TLRPC.TL_user_layer165.constructor:
                return new TLRPC.TL_user_layer165();
            case TLRPC.TL_user_layer104.constructor:
                return new TLRPC.TL_user_layer104();
            case TLRPC.TL_user_layer65.constructor:
                return new TLRPC.TL_user_layer65();
            case TLRPC.TL_user_old.constructor:
                return new TLRPC.TL_user_old();
            case TLRPC.TL_userContact_old.constructor:
                return new TLRPC.TL_userContact_old();
            case TLRPC.TL_userContact_old2.constructor:
                return new TLRPC.TL_userContact_old2();
            case TLRPC.TL_userDeleted_old.constructor:
                return new TLRPC.TL_userDeleted_old();
            case TLRPC.TL_userDeleted_old2.constructor:
                return new TLRPC.TL_userDeleted_old2();
            case TLRPC.TL_userForeign_old.constructor:
                return new TLRPC.TL_userForeign_old();
            case TLRPC.TL_userForeign_old2.constructor:
                return new TLRPC.TL_userForeign_old2();
            case TLRPC.TL_userRequest_old.constructor:
                return new TLRPC.TL_userRequest_old();
            case TLRPC.TL_userRequest_old2.constructor:
                return new TLRPC.TL_userRequest_old2();
            case TLRPC.TL_userSelf_old.constructor:
                return new TLRPC.TL_userSelf_old();
            case TLRPC.TL_userSelf_old2.constructor:
                return new TLRPC.TL_userSelf_old2();
            case TLRPC.TL_userSelf_old3.constructor:
                return new TLRPC.TL_userSelf_old3();
            case TLGen_User_userEmpty.constructor:
                return new TLGen_User_userEmpty();
            case TLGen_User_userEmpty_layer132.constructor:
                return new TLGen_User_userEmpty_layer132();
        }
        return null;
    }
}
