// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_messages_BotCallbackAnswer extends TLObject {
    public static final int constructor = 0x36585ea4;

    private int flags;
    public boolean alert;
    public boolean has_url;
    public boolean native_ui;
    public String message;
    public String url;
    public int cache_time;

    public static TLGen_messages_BotCallbackAnswer TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_messages_BotCallbackAnswer result = TLGen_messages_BotCallbackAnswer.constructor != constructor ? null : new TLGen_messages_BotCallbackAnswer();
        return TLdeserialize("messages.botCallbackAnswer", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "messages.botCallbackAnswer";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        alert = hasFlag(flags, FLAG_1);
        has_url = hasFlag(flags, FLAG_3);
        native_ui = hasFlag(flags, FLAG_4);
        if (hasFlag(flags, FLAG_0)) {
            message = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            url = stream.readString(exception);
        }
        cache_time = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, alert);
        flags = setFlag(flags, FLAG_3, has_url);
        flags = setFlag(flags, FLAG_4, native_ui);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(message);
        }
        if (hasFlag(flags, FLAG_2)) {
            stream.writeString(url);
        }
        stream.writeInt32(cache_time);
    }
}
