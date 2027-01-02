// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_Config extends TLObject {
    public static final int constructor = 0xcc1a241e;

    private int flags;
    public boolean default_p2p_contacts;
    public boolean preload_featured_stickers;
    public boolean revoke_pm_inbox;
    public boolean blocked_mode;
    public boolean force_try_ipv6;
    public boolean fpnv_allowed;
    public int date;
    public int expires;
    public boolean test_mode;
    public int this_dc;
    public ArrayList<TLGen_DcOption> dc_options = new ArrayList<>();
    public String dc_txt_domain_name;
    public int chat_size_max;
    public int megagroup_size_max;
    public int forwarded_count_max;
    public int online_update_period_ms;
    public int offline_blur_timeout_ms;
    public int offline_idle_timeout_ms;
    public int online_cloud_timeout_ms;
    public int notify_cloud_delay_ms;
    public int notify_default_delay_ms;
    public int push_chat_period_ms;
    public int push_chat_limit;
    public int edit_time_limit;
    public int revoke_time_limit;
    public int revoke_pm_time_limit;
    public int rating_e_decay;
    public int stickers_recent_limit;
    public int channels_read_media_period;
    public int tmp_sessions;
    public int call_receive_timeout_ms;
    public int call_ring_timeout_ms;
    public int call_connect_timeout_ms;
    public int call_packet_timeout_ms;
    public String me_url_prefix;
    public String autoupdate_url_prefix;
    public String gif_search_username;
    public String venue_search_username;
    public String img_search_username;
    public String static_maps_provider;
    public int caption_length_max;
    public int message_length_max;
    public int webfile_dc_id;
    public String suggested_lang_code;
    public int lang_pack_version;
    public int base_lang_pack_version;
    public TLRPC.Reaction reactions_default;
    public String autologin_token;

    public static TLGen_Config TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_Config result = TLGen_Config.constructor != constructor ? null : new TLGen_Config();
        return TLdeserialize("config", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "config";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        default_p2p_contacts = hasFlag(flags, FLAG_3);
        preload_featured_stickers = hasFlag(flags, FLAG_4);
        revoke_pm_inbox = hasFlag(flags, FLAG_6);
        blocked_mode = hasFlag(flags, FLAG_8);
        force_try_ipv6 = hasFlag(flags, FLAG_14);
        fpnv_allowed = hasFlag(flags, FLAG_17);
        date = stream.readInt32(exception);
        expires = stream.readInt32(exception);
        test_mode = stream.readBool(exception);
        this_dc = stream.readInt32(exception);
        dc_options = Vector.deserialize(stream, TLGen_DcOption::TLdeserialize, exception);
        dc_txt_domain_name = stream.readString(exception);
        chat_size_max = stream.readInt32(exception);
        megagroup_size_max = stream.readInt32(exception);
        forwarded_count_max = stream.readInt32(exception);
        online_update_period_ms = stream.readInt32(exception);
        offline_blur_timeout_ms = stream.readInt32(exception);
        offline_idle_timeout_ms = stream.readInt32(exception);
        online_cloud_timeout_ms = stream.readInt32(exception);
        notify_cloud_delay_ms = stream.readInt32(exception);
        notify_default_delay_ms = stream.readInt32(exception);
        push_chat_period_ms = stream.readInt32(exception);
        push_chat_limit = stream.readInt32(exception);
        edit_time_limit = stream.readInt32(exception);
        revoke_time_limit = stream.readInt32(exception);
        revoke_pm_time_limit = stream.readInt32(exception);
        rating_e_decay = stream.readInt32(exception);
        stickers_recent_limit = stream.readInt32(exception);
        channels_read_media_period = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_0)) {
            tmp_sessions = stream.readInt32(exception);
        }
        call_receive_timeout_ms = stream.readInt32(exception);
        call_ring_timeout_ms = stream.readInt32(exception);
        call_connect_timeout_ms = stream.readInt32(exception);
        call_packet_timeout_ms = stream.readInt32(exception);
        me_url_prefix = stream.readString(exception);
        if (hasFlag(flags, FLAG_7)) {
            autoupdate_url_prefix = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_9)) {
            gif_search_username = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_10)) {
            venue_search_username = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_11)) {
            img_search_username = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_12)) {
            static_maps_provider = stream.readString(exception);
        }
        caption_length_max = stream.readInt32(exception);
        message_length_max = stream.readInt32(exception);
        webfile_dc_id = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_2)) {
            suggested_lang_code = stream.readString(exception);
            lang_pack_version = stream.readInt32(exception);
            base_lang_pack_version = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_15)) {
            reactions_default = TLRPC.Reaction.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_16)) {
            autologin_token = stream.readString(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_3, default_p2p_contacts);
        flags = setFlag(flags, FLAG_4, preload_featured_stickers);
        flags = setFlag(flags, FLAG_6, revoke_pm_inbox);
        flags = setFlag(flags, FLAG_8, blocked_mode);
        flags = setFlag(flags, FLAG_14, force_try_ipv6);
        flags = setFlag(flags, FLAG_17, fpnv_allowed);
        stream.writeInt32(flags);
        stream.writeInt32(date);
        stream.writeInt32(expires);
        stream.writeBool(test_mode);
        stream.writeInt32(this_dc);
        Vector.serialize(stream, dc_options);
        stream.writeString(dc_txt_domain_name);
        stream.writeInt32(chat_size_max);
        stream.writeInt32(megagroup_size_max);
        stream.writeInt32(forwarded_count_max);
        stream.writeInt32(online_update_period_ms);
        stream.writeInt32(offline_blur_timeout_ms);
        stream.writeInt32(offline_idle_timeout_ms);
        stream.writeInt32(online_cloud_timeout_ms);
        stream.writeInt32(notify_cloud_delay_ms);
        stream.writeInt32(notify_default_delay_ms);
        stream.writeInt32(push_chat_period_ms);
        stream.writeInt32(push_chat_limit);
        stream.writeInt32(edit_time_limit);
        stream.writeInt32(revoke_time_limit);
        stream.writeInt32(revoke_pm_time_limit);
        stream.writeInt32(rating_e_decay);
        stream.writeInt32(stickers_recent_limit);
        stream.writeInt32(channels_read_media_period);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt32(tmp_sessions);
        }
        stream.writeInt32(call_receive_timeout_ms);
        stream.writeInt32(call_ring_timeout_ms);
        stream.writeInt32(call_connect_timeout_ms);
        stream.writeInt32(call_packet_timeout_ms);
        stream.writeString(me_url_prefix);
        if (hasFlag(flags, FLAG_7)) {
            stream.writeString(autoupdate_url_prefix);
        }
        if (hasFlag(flags, FLAG_9)) {
            stream.writeString(gif_search_username);
        }
        if (hasFlag(flags, FLAG_10)) {
            stream.writeString(venue_search_username);
        }
        if (hasFlag(flags, FLAG_11)) {
            stream.writeString(img_search_username);
        }
        if (hasFlag(flags, FLAG_12)) {
            stream.writeString(static_maps_provider);
        }
        stream.writeInt32(caption_length_max);
        stream.writeInt32(message_length_max);
        stream.writeInt32(webfile_dc_id);
        if (hasFlag(flags, FLAG_2)) {
            stream.writeString(suggested_lang_code);
            stream.writeInt32(lang_pack_version);
            stream.writeInt32(base_lang_pack_version);
        }
        if (hasFlag(flags, FLAG_15)) {
            reactions_default.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_16)) {
            stream.writeString(autologin_token);
        }
    }
}
