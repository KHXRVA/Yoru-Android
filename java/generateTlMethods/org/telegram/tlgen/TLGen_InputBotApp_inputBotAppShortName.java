// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputBotApp_inputBotAppShortName extends TLGen_InputBotApp {
    public static final int constructor = 0x908c0407;

    public TLGen_InputUser bot_id;
    public String short_name;

    @Override
    public String getName() {
        return "inputBotAppShortName";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        bot_id = TLGen_InputUser.TLdeserialize(stream, stream.readInt32(exception), exception);
        short_name = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        bot_id.serializeToStream(stream);
        stream.writeString(short_name);
    }
}
