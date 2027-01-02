// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_keyboard;

public final class TLMethod_bots_getRequestedWebViewButton extends TLMethod<TL_keyboard.KeyboardButton> {
    public static final int constructor = 0xbf25b7f3;

    public TLGen_InputUser bot;
    public String webapp_req_id;

    @Override
    public String getName() {
        return "bots.getRequestedWebViewButton";
    }

    @Override
    public TL_keyboard.KeyboardButton deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TL_keyboard.KeyboardButton.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        bot.serializeToStream(stream);
        stream.writeString(webapp_req_id);
    }
}
