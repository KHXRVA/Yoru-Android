// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateChannelAvailableMessages extends TLGen_Update {
    public static final int constructor = 0xb23fc698;

    public long channel_id;
    public int available_min_id;

    @Override
    public String getName() {
        return "updateChannelAvailableMessages";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        channel_id = stream.readInt64(exception);
        available_min_id = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(channel_id);
        stream.writeInt32(available_min_id);
    }
}
