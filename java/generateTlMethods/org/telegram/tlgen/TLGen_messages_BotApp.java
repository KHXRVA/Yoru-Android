// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_messages_BotApp extends TLObject {
    public static final int constructor = 0xeb50adf5;

    private int flags;
    public boolean inactive;
    public boolean request_write_access;
    public boolean has_settings;
    public TLGen_BotApp app;

    public static TLGen_messages_BotApp TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_messages_BotApp result = TLGen_messages_BotApp.constructor != constructor ? null : new TLGen_messages_BotApp();
        return TLdeserialize("messages.botApp", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "messages.botApp";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        inactive = hasFlag(flags, FLAG_0);
        request_write_access = hasFlag(flags, FLAG_1);
        has_settings = hasFlag(flags, FLAG_2);
        app = TLGen_BotApp.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, inactive);
        flags = setFlag(flags, FLAG_1, request_write_access);
        flags = setFlag(flags, FLAG_2, has_settings);
        stream.writeInt32(flags);
        app.serializeToStream(stream);
    }
}
