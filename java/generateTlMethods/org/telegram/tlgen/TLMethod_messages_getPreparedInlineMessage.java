// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_getPreparedInlineMessage extends TLMethod<TLGen_messages_PreparedInlineMessage> {
    public static final int constructor = 0x857ebdb8;

    public TLGen_InputUser bot;
    public String id;

    @Override
    public String getName() {
        return "messages.getPreparedInlineMessage";
    }

    @Override
    public TLGen_messages_PreparedInlineMessage deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_PreparedInlineMessage.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        bot.serializeToStream(stream);
        stream.writeString(id);
    }
}
