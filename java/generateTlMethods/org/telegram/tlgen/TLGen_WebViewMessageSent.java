// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_WebViewMessageSent extends TLObject {
    public static final int constructor = 0xc94511c;

    private int flags;
    public TLGen_InputBotInlineMessageID msg_id;

    public static TLGen_WebViewMessageSent TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_WebViewMessageSent result = TLGen_WebViewMessageSent.constructor != constructor ? null : new TLGen_WebViewMessageSent();
        return TLdeserialize("webViewMessageSent", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "webViewMessageSent";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_0)) {
            msg_id = TLGen_InputBotInlineMessageID.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, msg_id != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            msg_id.serializeToStream(stream);
        }
    }
}
