// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_toncenter_getStreamingUrl extends TLMethod<TLGen_toncenter_StreamingUrl> {
    public static final int constructor = 0xcdaf63c7;

    @Override
    public String getName() {
        return "toncenter.getStreamingUrl";
    }

    @Override
    public TLGen_toncenter_StreamingUrl deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_toncenter_StreamingUrl.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
