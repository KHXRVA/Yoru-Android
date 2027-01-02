// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

public final class TLMethod_stories_readStories extends TLMethod<Vector<Vector.Int>> {
    public static final int constructor = 0xa556dac8;

    public TLGen_InputPeer peer;
    public int max_id;

    @Override
    public String getName() {
        return "stories.readStories";
    }

    @Override
    public Vector<Vector.Int> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return Vector.TLDeserializeInt(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        stream.writeInt32(max_id);
    }
}
