// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_getDiscussionMessage extends TLMethod<TLGen_messages_DiscussionMessage> {
    public static final int constructor = 0x446972fd;

    public TLGen_InputPeer peer;
    public int msg_id;

    @Override
    public String getName() {
        return "messages.getDiscussionMessage";
    }

    @Override
    public TLGen_messages_DiscussionMessage deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_DiscussionMessage.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        stream.writeInt32(msg_id);
    }
}
