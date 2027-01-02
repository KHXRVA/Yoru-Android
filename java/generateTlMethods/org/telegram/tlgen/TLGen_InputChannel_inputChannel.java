// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public class TLGen_InputChannel_inputChannel extends TLGen_InputChannel {
    public static final int constructor = 0xf35aec28;

    @Override
    public String getName() {
        return "inputChannel";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        channel_id = stream.readInt64(exception);
        access_hash = stream.readInt64(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(channel_id);
        stream.writeInt64(access_hash);
    }
}
