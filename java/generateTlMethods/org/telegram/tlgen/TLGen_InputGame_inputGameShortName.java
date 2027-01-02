// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputGame_inputGameShortName extends TLGen_InputGame {
    public static final int constructor = 0xc331e80a;

    @Override
    public String getName() {
        return "inputGameShortName";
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
