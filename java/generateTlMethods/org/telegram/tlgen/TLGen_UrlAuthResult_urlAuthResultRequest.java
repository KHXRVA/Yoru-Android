// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_UrlAuthResult_urlAuthResultRequest extends TLGen_UrlAuthResult {
    public static final int constructor = 0xbdca6167;

    public int flags;
    public boolean request_write_access;
    public boolean request_phone_number;
    public boolean match_codes_first;
    public boolean is_app;
    public boolean request_wallet;
    public TLGen_User bot;
    public String domain;
    public String browser;
    public String platform;
    public String ip;
    public String region;
    public ArrayList<String> match_codes = new ArrayList<>();
    public long user_id_hint;
    public String verified_app_name;
    public long tc_session_id;
    public String tc_client_id;

    @Override
    public String getName() {
        return "urlAuthResultRequest";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        request_write_access = hasFlag(flags, FLAG_0);
        request_phone_number = hasFlag(flags, FLAG_1);
        match_codes_first = hasFlag(flags, FLAG_5);
        is_app = hasFlag(flags, FLAG_6);
        request_wallet = hasFlag(flags, FLAG_8);
        bot = TLGen_User.TLdeserialize(stream, stream.readInt32(exception), exception);
        domain = stream.readString(exception);
        if (hasFlag(flags, FLAG_2)) {
            browser = stream.readString(exception);
            platform = stream.readString(exception);
            ip = stream.readString(exception);
            region = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_3)) {
            match_codes = Vector.deserializeString(stream, exception);
        }
        if (hasFlag(flags, FLAG_4)) {
            user_id_hint = stream.readInt64(exception);
        }
        if (hasFlag(flags, FLAG_7)) {
            verified_app_name = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_9)) {
            tc_session_id = stream.readInt64(exception);
        }
        if (hasFlag(flags, FLAG_10)) {
            tc_client_id = stream.readString(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, request_write_access);
        flags = setFlag(flags, FLAG_1, request_phone_number);
        flags = setFlag(flags, FLAG_5, match_codes_first);
        flags = setFlag(flags, FLAG_6, is_app);
        flags = setFlag(flags, FLAG_8, request_wallet);
        stream.writeInt32(flags);
        bot.serializeToStream(stream);
        stream.writeString(domain);
        if (hasFlag(flags, FLAG_2)) {
            stream.writeString(browser);
            stream.writeString(platform);
            stream.writeString(ip);
            stream.writeString(region);
        }
        if (hasFlag(flags, FLAG_3)) {
            Vector.serializeString(stream, match_codes);
        }
        if (hasFlag(flags, FLAG_4)) {
            stream.writeInt64(user_id_hint);
        }
        if (hasFlag(flags, FLAG_7)) {
            stream.writeString(verified_app_name);
        }
        if (hasFlag(flags, FLAG_9)) {
            stream.writeInt64(tc_session_id);
        }
        if (hasFlag(flags, FLAG_10)) {
            stream.writeString(tc_client_id);
        }
    }
}
