// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updatePinnedForumTopic extends TLGen_Update {
    public static final int constructor = 0x683b2c52;

    private int flags;
    public boolean pinned;
    public TLGen_Peer peer;
    public int topic_id;

    @Override
    public String getName() {
        return "updatePinnedForumTopic";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        pinned = hasFlag(flags, FLAG_0);
        peer = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        topic_id = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, pinned);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        stream.writeInt32(topic_id);
    }
}
