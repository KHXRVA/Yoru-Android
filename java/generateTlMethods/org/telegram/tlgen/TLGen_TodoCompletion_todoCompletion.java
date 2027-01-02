// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public class TLGen_TodoCompletion_todoCompletion extends TLGen_TodoCompletion {
    public static final int constructor = 0x221bb5e4;

    @Override
    public String getName() {
        return "todoCompletion";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        id = stream.readInt32(exception);
        completed_by = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        date = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(id);
        completed_by.serializeToStream(stream);
        stream.writeInt32(date);
    }
}
