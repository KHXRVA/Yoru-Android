// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_requestSimpleWebView extends TLMethod<TLGen_WebViewResult> {
    public static final int constructor = 0x413a3e73;

    private int flags;
    public boolean from_switch_webview;
    public boolean from_side_menu;
    public boolean compact;
    public boolean fullscreen;
    public TLGen_InputUser bot;
    public String url;
    public String start_param;
    public TLGen_DataJSON theme_params;
    public String platform;

    @Override
    public String getName() {
        return "messages.requestSimpleWebView";
    }

    @Override
    public TLGen_WebViewResult deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_WebViewResult.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, from_switch_webview);
        flags = setFlag(flags, FLAG_2, from_side_menu);
        flags = setFlag(flags, FLAG_7, compact);
        flags = setFlag(flags, FLAG_8, fullscreen);
        flags = setFlag(flags, FLAG_3, url != null);
        flags = setFlag(flags, FLAG_4, start_param != null);
        flags = setFlag(flags, FLAG_0, theme_params != null);
        stream.writeInt32(flags);
        bot.serializeToStream(stream);
        if (hasFlag(flags, FLAG_3)) {
            stream.writeString(url);
        }
        if (hasFlag(flags, FLAG_4)) {
            stream.writeString(start_param);
        }
        if (hasFlag(flags, FLAG_0)) {
            theme_params.serializeToStream(stream);
        }
        stream.writeString(platform);
    }
}
