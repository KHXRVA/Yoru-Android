// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_requestAppWebView extends TLMethod<TLGen_WebViewResult> {
    public static final int constructor = 0x53618bce;

    private int flags;
    public boolean write_allowed;
    public boolean compact;
    public boolean fullscreen;
    public TLGen_InputPeer peer;
    public TLGen_InputBotApp app;
    public String start_param;
    public TLGen_DataJSON theme_params;
    public String platform;

    @Override
    public String getName() {
        return "messages.requestAppWebView";
    }

    @Override
    public TLGen_WebViewResult deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_WebViewResult.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, write_allowed);
        flags = setFlag(flags, FLAG_7, compact);
        flags = setFlag(flags, FLAG_8, fullscreen);
        flags = setFlag(flags, FLAG_1, start_param != null);
        flags = setFlag(flags, FLAG_2, theme_params != null);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        app.serializeToStream(stream);
        if (hasFlag(flags, FLAG_1)) {
            stream.writeString(start_param);
        }
        if (hasFlag(flags, FLAG_2)) {
            theme_params.serializeToStream(stream);
        }
        stream.writeString(platform);
    }
}
