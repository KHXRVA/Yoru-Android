// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_MessageAction_messageActionGroupCall extends TLGen_MessageAction {
    public static final int constructor = 0x7a0d7f42;

    @Override
    public String getName() {
        return "messageActionGroupCall";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        call = TLGen_InputGroupCall.TLdeserialize(stream, stream.readInt32(exception), exception);
        if (hasFlag(flags, FLAG_0)) {
            duration = stream.readInt32(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        call.serializeToStream(stream);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt32(duration);
        }
    }
}
