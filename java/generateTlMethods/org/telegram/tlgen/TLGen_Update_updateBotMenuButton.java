// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateBotMenuButton extends TLGen_Update {
    public static final int constructor = 0x14b85813;

    public long bot_id;
    public TLGen_BotMenuButton button;

    @Override
    public String getName() {
        return "updateBotMenuButton";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        bot_id = stream.readInt64(exception);
        button = TLGen_BotMenuButton.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(bot_id);
        button.serializeToStream(stream);
    }
}
