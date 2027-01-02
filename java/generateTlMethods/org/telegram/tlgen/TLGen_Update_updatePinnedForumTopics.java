// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_Update_updatePinnedForumTopics extends TLGen_Update {
    public static final int constructor = 0xdef143d0;

    private int flags;
    public TLGen_Peer peer;
    public ArrayList<Integer> order;

    @Override
    public String getName() {
        return "updatePinnedForumTopics";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        peer = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        if (hasFlag(flags, FLAG_0)) {
            order = Vector.deserializeInt(stream, exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, order != null);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        if (hasFlag(flags, FLAG_0)) {
            Vector.serializeInt(stream, order);
        }
    }
}
