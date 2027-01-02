// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputGroupCall_inputGroupCallInviteMessage extends TLGen_InputGroupCall {
    public static final int constructor = 0x8c10603f;

    @Override
    public String getName() {
        return "inputGroupCallInviteMessage";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        msg_id = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(msg_id);
    }
}
