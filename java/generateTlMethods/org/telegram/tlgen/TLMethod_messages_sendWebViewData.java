// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_sendWebViewData extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0xdc0242c8;

    public TLGen_InputUser bot;
    public long random_id;
    public String button_text;
    public String data;

    @Override
    public String getName() {
        return "messages.sendWebViewData";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        bot.serializeToStream(stream);
        stream.writeInt64(random_id);
        stream.writeString(button_text);
        stream.writeString(data);
    }
}
