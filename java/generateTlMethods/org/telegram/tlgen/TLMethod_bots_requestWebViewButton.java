// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_keyboard;

public final class TLMethod_bots_requestWebViewButton extends TLMethod<TLGen_bots_RequestedButton> {
    public static final int constructor = 0x31a2a35e;

    public TLGen_InputUser user_id;
    public TL_keyboard.KeyboardButton button;

    @Override
    public String getName() {
        return "bots.requestWebViewButton";
    }

    @Override
    public TLGen_bots_RequestedButton deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_bots_RequestedButton.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        user_id.serializeToStream(stream);
        button.serializeToStream(stream);
    }
}
