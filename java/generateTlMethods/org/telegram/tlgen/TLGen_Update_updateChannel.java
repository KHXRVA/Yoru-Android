// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateChannel extends TLGen_Update {
    public static final int constructor = 0x635b4c09;

    public long channel_id;

    @Override
    public String getName() {
        return "updateChannel";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        channel_id = stream.readInt64(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(channel_id);
    }
}
