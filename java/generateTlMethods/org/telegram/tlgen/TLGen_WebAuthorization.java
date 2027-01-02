// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_WebAuthorization extends TLObject {
    public static final int constructor = 0xa6f8f452;

    public long hash;
    public long bot_id;
    public String domain;
    public String browser;
    public String platform;
    public int date_created;
    public int date_active;
    public String ip;
    public String region;

    public static TLGen_WebAuthorization TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_WebAuthorization result = TLGen_WebAuthorization.constructor != constructor ? null : new TLGen_WebAuthorization();
        return TLdeserialize("webAuthorization", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "webAuthorization";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        hash = stream.readInt64(exception);
        bot_id = stream.readInt64(exception);
        domain = stream.readString(exception);
        browser = stream.readString(exception);
        platform = stream.readString(exception);
        date_created = stream.readInt32(exception);
        date_active = stream.readInt32(exception);
        ip = stream.readString(exception);
        region = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(hash);
        stream.writeInt64(bot_id);
        stream.writeString(domain);
        stream.writeString(browser);
        stream.writeString(platform);
        stream.writeInt32(date_created);
        stream.writeInt32(date_active);
        stream.writeString(ip);
        stream.writeString(region);
    }
}
