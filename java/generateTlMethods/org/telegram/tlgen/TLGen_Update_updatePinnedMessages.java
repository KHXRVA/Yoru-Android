// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_Update_updatePinnedMessages extends TLGen_Update {
    public static final int constructor = 0xed85eab5;

    private int flags;
    public boolean pinned;
    public TLGen_Peer peer;
    public ArrayList<Integer> messages = new ArrayList<>();
    public int pts;
    public int pts_count;

    @Override
    public String getName() {
        return "updatePinnedMessages";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        pinned = hasFlag(flags, FLAG_0);
        peer = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        messages = Vector.deserializeInt(stream, exception);
        pts = stream.readInt32(exception);
        pts_count = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, pinned);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        Vector.serializeInt(stream, messages);
        stream.writeInt32(pts);
        stream.writeInt32(pts_count);
    }
}
