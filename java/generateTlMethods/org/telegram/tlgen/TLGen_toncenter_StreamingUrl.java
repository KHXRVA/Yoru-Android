// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_toncenter_StreamingUrl extends TLObject {
    public static final int constructor = 0x19887601;

    public String url;
    public int expires;

    public static TLGen_toncenter_StreamingUrl TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_toncenter_StreamingUrl result = TLGen_toncenter_StreamingUrl.constructor != constructor ? null : new TLGen_toncenter_StreamingUrl();
        return TLdeserialize("toncenter.streamingUrl", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "toncenter.streamingUrl";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        url = stream.readString(exception);
        expires = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(url);
        stream.writeInt32(expires);
    }
}
