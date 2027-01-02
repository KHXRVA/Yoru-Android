// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateChannelMessageViews extends TLGen_Update {
    public static final int constructor = 0xf226ac08;

    public long channel_id;
    public int id;
    public int views;

    @Override
    public String getName() {
        return "updateChannelMessageViews";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        channel_id = stream.readInt64(exception);
        id = stream.readInt32(exception);
        views = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(channel_id);
        stream.writeInt32(id);
        stream.writeInt32(views);
    }
}
