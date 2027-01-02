// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_hideChatJoinRequest extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0x7fe7e815;

    private int flags;
    public boolean approved;
    public TLGen_InputPeer peer;
    public TLGen_InputUser user_id;

    @Override
    public String getName() {
        return "messages.hideChatJoinRequest";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, approved);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        user_id.serializeToStream(stream);
    }
}
