// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateNewBotConnection extends TLGen_Update {
    public static final int constructor = 0xb22083a6;

    private int flags;
    public boolean confirmed;
    public long bot_id;
    public int date;
    public String device;
    public String location;

    @Override
    public String getName() {
        return "updateNewBotConnection";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        confirmed = hasFlag(flags, FLAG_0);
        bot_id = stream.readInt64(exception);
        if (hasFlag(flags, FLAG_1)) {
            date = stream.readInt32(exception);
            device = stream.readString(exception);
            location = stream.readString(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, confirmed);
        stream.writeInt32(flags);
        stream.writeInt64(bot_id);
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt32(date);
            stream.writeString(device);
            stream.writeString(location);
        }
    }
}
