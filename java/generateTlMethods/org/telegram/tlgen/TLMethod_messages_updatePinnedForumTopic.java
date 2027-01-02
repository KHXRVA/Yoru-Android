// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_updatePinnedForumTopic extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0x175df251;

    public TLGen_InputPeer peer;
    public int topic_id;
    public boolean pinned;

    @Override
    public String getName() {
        return "messages.updatePinnedForumTopic";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        stream.writeInt32(topic_id);
        stream.writeBool(pinned);
    }
}
