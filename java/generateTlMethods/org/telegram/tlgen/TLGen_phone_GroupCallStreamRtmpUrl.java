// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_phone_GroupCallStreamRtmpUrl extends TLObject {
    public static final int constructor = 0x2dbf3432;

    public String url;
    public String key;

    public static TLGen_phone_GroupCallStreamRtmpUrl TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_phone_GroupCallStreamRtmpUrl result = TLGen_phone_GroupCallStreamRtmpUrl.constructor != constructor ? null : new TLGen_phone_GroupCallStreamRtmpUrl();
        return TLdeserialize("phone.groupCallStreamRtmpUrl", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "phone.groupCallStreamRtmpUrl";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        url = stream.readString(exception);
        key = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(url);
        stream.writeString(key);
    }
}
