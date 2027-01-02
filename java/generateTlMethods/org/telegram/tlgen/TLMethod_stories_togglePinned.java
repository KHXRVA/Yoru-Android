// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_stories_togglePinned extends TLMethod<Vector<Vector.Int>> {
    public static final int constructor = 0x9a75a1ef;

    public TLGen_InputPeer peer;
    public ArrayList<Integer> id = new ArrayList<>();
    public boolean pinned;

    @Override
    public String getName() {
        return "stories.togglePinned";
    }

    @Override
    public Vector<Vector.Int> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return Vector.TLDeserializeInt(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        Vector.serializeInt(stream, id);
        stream.writeBool(pinned);
    }
}
