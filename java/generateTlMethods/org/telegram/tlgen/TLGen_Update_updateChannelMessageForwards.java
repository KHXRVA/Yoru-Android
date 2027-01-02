// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateChannelMessageForwards extends TLGen_Update {
    public static final int constructor = 0xd29a27f4;

    public long channel_id;
    public int id;
    public int forwards;

    @Override
    public String getName() {
        return "updateChannelMessageForwards";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        channel_id = stream.readInt64(exception);
        id = stream.readInt32(exception);
        forwards = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(channel_id);
        stream.writeInt32(id);
        stream.writeInt32(forwards);
    }
}
