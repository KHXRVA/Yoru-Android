// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_InlineBotWebView extends TLObject {
    public static final int constructor = 0xb57295d5;

    public String text;
    public String url;

    public static TLGen_InlineBotWebView TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_InlineBotWebView result = TLGen_InlineBotWebView.constructor != constructor ? null : new TLGen_InlineBotWebView();
        return TLdeserialize("inlineBotWebView", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "inlineBotWebView";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        text = stream.readString(exception);
        url = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(text);
        stream.writeString(url);
    }
}
