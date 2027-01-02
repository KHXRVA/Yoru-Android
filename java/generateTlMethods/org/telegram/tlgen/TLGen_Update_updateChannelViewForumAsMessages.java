// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateChannelViewForumAsMessages extends TLGen_Update {
    public static final int constructor = 0x7b68920;

    public long channel_id;
    public boolean enabled;

    @Override
    public String getName() {
        return "updateChannelViewForumAsMessages";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        channel_id = stream.readInt64(exception);
        enabled = stream.readBool(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(channel_id);
        stream.writeBool(enabled);
    }
}
