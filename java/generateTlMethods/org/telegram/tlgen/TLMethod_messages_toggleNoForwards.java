// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_toggleNoForwards extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0xb2081a35;

    public int flags;
    public TLGen_InputPeer peer;
    public boolean enabled;
    public int request_msg_id;

    @Override
    public String getName() {
        return "messages.toggleNoForwards";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        stream.writeBool(enabled);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt32(request_msg_id);
        }
    }
}
