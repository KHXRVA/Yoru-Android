// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public class TLGen_BotCommand_botCommand extends TLGen_BotCommand {
    public static final int constructor = 0x9852d6d2;

    int flags;

    @Override
    public String getName() {
        return "botCommand";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        ephemeral = hasFlag(flags, FLAG_0);
        command = stream.readString(exception);
        description = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, ephemeral);
        stream.writeInt32(flags);
        stream.writeString(command);
        stream.writeString(description);
    }
}
