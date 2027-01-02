// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_messages_BotWidgetQueryAnswer extends TLObject {
    public static final int constructor = 0x95b73023;

    private int flags;
    public String result;

    public static TLGen_messages_BotWidgetQueryAnswer TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_messages_BotWidgetQueryAnswer result = TLGen_messages_BotWidgetQueryAnswer.constructor != constructor ? null : new TLGen_messages_BotWidgetQueryAnswer();
        return TLdeserialize("messages.botWidgetQueryAnswer", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "messages.botWidgetQueryAnswer";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_0)) {
            result = stream.readString(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, result != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(result);
        }
    }
}
