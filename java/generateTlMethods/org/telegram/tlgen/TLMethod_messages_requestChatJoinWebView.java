// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_requestChatJoinWebView extends TLMethod<TLGen_WebViewResult> {
    public static final int constructor = 0xba9ee679;

    private int flags;
    public long query_id;
    public TLGen_DataJSON theme_params;
    public String platform;

    @Override
    public String getName() {
        return "messages.requestChatJoinWebView";
    }

    @Override
    public TLGen_WebViewResult deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_WebViewResult.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, theme_params != null);
        stream.writeInt32(flags);
        stream.writeInt64(query_id);
        if (hasFlag(flags, FLAG_0)) {
            theme_params.serializeToStream(stream);
        }
        stream.writeString(platform);
    }
}
