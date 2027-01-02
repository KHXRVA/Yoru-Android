// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateGroupCallMessage extends TLGen_Update {
    public static final int constructor = 0xd8326f0d;

    public TLGen_InputGroupCall call;
    public TLGen_GroupCallMessage message;

    @Override
    public String getName() {
        return "updateGroupCallMessage";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        call = TLGen_InputGroupCall.TLdeserialize(stream, stream.readInt32(exception), exception);
        message = TLGen_GroupCallMessage.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        call.serializeToStream(stream);
        message.serializeToStream(stream);
    }
}
