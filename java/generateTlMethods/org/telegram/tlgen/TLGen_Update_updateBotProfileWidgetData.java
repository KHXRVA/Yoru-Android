// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateBotProfileWidgetData extends TLGen_Update {
    public static final int constructor = 0xe8c61aa8;

    public long bot_id;
    public String chat_data;

    @Override
    public String getName() {
        return "updateBotProfileWidgetData";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        bot_id = stream.readInt64(exception);
        chat_data = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(bot_id);
        stream.writeString(chat_data);
    }
}
