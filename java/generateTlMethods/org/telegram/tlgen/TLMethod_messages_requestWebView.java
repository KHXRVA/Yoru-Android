// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_requestWebView extends TLMethod<TLGen_WebViewResult> {
    public static final int constructor = 0x269dc2c1;

    private int flags;
    public boolean from_bot_menu;
    public boolean silent;
    public boolean compact;
    public boolean fullscreen;
    public TLGen_InputPeer peer;
    public TLGen_InputUser bot;
    public String url;
    public String start_param;
    public TLGen_DataJSON theme_params;
    public String platform;
    public TLGen_InputReplyTo reply_to;
    public TLGen_InputPeer send_as;

    @Override
    public String getName() {
        return "messages.requestWebView";
    }

    @Override
    public TLGen_WebViewResult deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_WebViewResult.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_4, from_bot_menu);
        flags = setFlag(flags, FLAG_5, silent);
        flags = setFlag(flags, FLAG_7, compact);
        flags = setFlag(flags, FLAG_8, fullscreen);
        flags = setFlag(flags, FLAG_1, url != null);
        flags = setFlag(flags, FLAG_3, start_param != null);
        flags = setFlag(flags, FLAG_2, theme_params != null);
        flags = setFlag(flags, FLAG_0, reply_to != null);
        flags = setFlag(flags, FLAG_13, send_as != null);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        bot.serializeToStream(stream);
        if (hasFlag(flags, FLAG_1)) {
            stream.writeString(url);
        }
        if (hasFlag(flags, FLAG_3)) {
            stream.writeString(start_param);
        }
        if (hasFlag(flags, FLAG_2)) {
            theme_params.serializeToStream(stream);
        }
        stream.writeString(platform);
        if (hasFlag(flags, FLAG_0)) {
            reply_to.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_13)) {
            send_as.serializeToStream(stream);
        }
    }
}
