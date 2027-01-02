// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_stories_getPeerMaxIDs extends TLMethod<Vector<TLGen_RecentStory>> {
    public static final int constructor = 0x78499170;

    public ArrayList<TLGen_InputPeer> id = new ArrayList<>();

    @Override
    public String getName() {
        return "stories.getPeerMaxIDs";
    }

    @Override
    public Vector<TLGen_RecentStory> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return Vector.TLDeserialize(stream, constructor, exception, TLGen_RecentStory::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, id);
    }
}
