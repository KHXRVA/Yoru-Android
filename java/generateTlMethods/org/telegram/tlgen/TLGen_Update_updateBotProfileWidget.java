// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateBotProfileWidget extends TLGen_Update {
    public static final int constructor = 0x8ecbfbed;

    private int flags;
    public long bot_id;
    public TLGen_BotProfileWidget widget;

    @Override
    public String getName() {
        return "updateBotProfileWidget";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        bot_id = stream.readInt64(exception);
        if (hasFlag(flags, FLAG_0)) {
            widget = TLGen_BotProfileWidget.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, widget != null);
        stream.writeInt32(flags);
        stream.writeInt64(bot_id);
        if (hasFlag(flags, FLAG_0)) {
            widget.serializeToStream(stream);
        }
    }
}
