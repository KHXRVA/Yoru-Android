// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_messages_getForumTopicsByID extends TLMethod<TLGen_messages_ForumTopics> {
    public static final int constructor = 0xaf0a4a08;

    public TLGen_InputPeer peer;
    public ArrayList<Integer> topics = new ArrayList<>();

    @Override
    public String getName() {
        return "messages.getForumTopicsByID";
    }

    @Override
    public TLGen_messages_ForumTopics deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_ForumTopics.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        Vector.serializeInt(stream, topics);
    }
}
