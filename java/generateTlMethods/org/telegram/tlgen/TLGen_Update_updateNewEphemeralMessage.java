// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateNewEphemeralMessage extends TLGen_Update {
    public static final int constructor = 0x20bcbba1;

    public TLGen_EphemeralMessage message;

    @Override
    public String getName() {
        return "updateNewEphemeralMessage";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        message = TLGen_EphemeralMessage.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        message.serializeToStream(stream);
    }
}
