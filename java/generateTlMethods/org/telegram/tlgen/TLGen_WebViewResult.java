// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_WebViewResult extends TLObject {
    public static final int constructor = 0x4d22ff98;

    private int flags;
    public boolean fullsize;
    public boolean fullscreen;
    public boolean same_origin;
    public long query_id;
    public String url;

    public static TLGen_WebViewResult TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_WebViewResult result = TLGen_WebViewResult.constructor != constructor ? null : new TLGen_WebViewResult();
        return TLdeserialize("webViewResultUrl", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "webViewResultUrl";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        fullsize = hasFlag(flags, FLAG_1);
        fullscreen = hasFlag(flags, FLAG_2);
        same_origin = hasFlag(flags, FLAG_3);
        if (hasFlag(flags, FLAG_0)) {
            query_id = stream.readInt64(exception);
        }
        url = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, fullsize);
        flags = setFlag(flags, FLAG_2, fullscreen);
        flags = setFlag(flags, FLAG_3, same_origin);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt64(query_id);
        }
        stream.writeString(url);
    }
}
