// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputReplyTo_inputReplyToEphemeralMessage extends TLGen_InputReplyTo {
    public static final int constructor = 0x4119b95e;

    public int id;

    @Override
    public String getName() {
        return "inputReplyToEphemeralMessage";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        id = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(id);
    }
}
