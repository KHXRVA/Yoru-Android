// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_messages_reorderPinnedForumTopics extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0xe7841f0;

    private int flags;
    public boolean force;
    public TLGen_InputPeer peer;
    public ArrayList<Integer> order = new ArrayList<>();

    @Override
    public String getName() {
        return "messages.reorderPinnedForumTopics";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, force);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        Vector.serializeInt(stream, order);
    }
}
