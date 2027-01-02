// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_Authorization extends TLObject {
    public static final int constructor = 0xad01d61d;

    public int flags;
    public boolean current;
    public boolean official_app;
    public boolean password_pending;
    public boolean encrypted_requests_disabled;
    public boolean call_requests_disabled;
    public boolean unconfirmed;
    public boolean sim_bind_primary;
    public long hash;
    public String device_model;
    public String platform;
    public String system_version;
    public int api_id;
    public String app_name;
    public String app_version;
    public int date_created;
    public int date_active;
    public String ip;
    public String country;
    public String region;

    public static TLGen_Authorization TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_Authorization result = TLGen_Authorization.constructor != constructor ? null : new TLGen_Authorization();
        return TLdeserialize("authorization", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "authorization";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        current = hasFlag(flags, FLAG_0);
        official_app = hasFlag(flags, FLAG_1);
        password_pending = hasFlag(flags, FLAG_2);
        encrypted_requests_disabled = hasFlag(flags, FLAG_3);
        call_requests_disabled = hasFlag(flags, FLAG_4);
        unconfirmed = hasFlag(flags, FLAG_5);
        sim_bind_primary = hasFlag(flags, FLAG_6);
        hash = stream.readInt64(exception);
        device_model = stream.readString(exception);
        platform = stream.readString(exception);
        system_version = stream.readString(exception);
        api_id = stream.readInt32(exception);
        app_name = stream.readString(exception);
        app_version = stream.readString(exception);
        date_created = stream.readInt32(exception);
        date_active = stream.readInt32(exception);
        ip = stream.readString(exception);
        country = stream.readString(exception);
        region = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, current);
        flags = setFlag(flags, FLAG_1, official_app);
        flags = setFlag(flags, FLAG_2, password_pending);
        flags = setFlag(flags, FLAG_3, encrypted_requests_disabled);
        flags = setFlag(flags, FLAG_4, call_requests_disabled);
        flags = setFlag(flags, FLAG_5, unconfirmed);
        flags = setFlag(flags, FLAG_6, sim_bind_primary);
        stream.writeInt32(flags);
        stream.writeInt64(hash);
        stream.writeString(device_model);
        stream.writeString(platform);
        stream.writeString(system_version);
        stream.writeInt32(api_id);
        stream.writeString(app_name);
        stream.writeString(app_version);
        stream.writeInt32(date_created);
        stream.writeInt32(date_active);
        stream.writeString(ip);
        stream.writeString(country);
        stream.writeString(region);
    }
}
