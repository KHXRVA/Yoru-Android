// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_getBotApp extends TLMethod<TLGen_messages_BotApp> {
    public static final int constructor = 0x34fdc5c3;

    public TLGen_InputBotApp app;
    public long hash;

    @Override
    public String getName() {
        return "messages.getBotApp";
    }

    @Override
    public TLGen_messages_BotApp deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_BotApp.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        app.serializeToStream(stream);
        stream.writeInt64(hash);
    }
}
