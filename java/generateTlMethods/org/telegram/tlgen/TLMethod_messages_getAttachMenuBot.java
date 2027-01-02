// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_getAttachMenuBot extends TLMethod<TLGen_AttachMenuBotsBot> {
    public static final int constructor = 0x77216192;

    public TLGen_InputUser bot;

    @Override
    public String getName() {
        return "messages.getAttachMenuBot";
    }

    @Override
    public TLGen_AttachMenuBotsBot deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_AttachMenuBotsBot.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        bot.serializeToStream(stream);
    }
}
