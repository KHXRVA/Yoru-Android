// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_bots_getBotMenuButton extends TLMethod<TLGen_BotMenuButton> {
    public static final int constructor = 0x9c60eb28;

    public TLGen_InputUser user_id;

    @Override
    public String getName() {
        return "bots.getBotMenuButton";
    }

    @Override
    public TLGen_BotMenuButton deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_BotMenuButton.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        user_id.serializeToStream(stream);
    }
}
