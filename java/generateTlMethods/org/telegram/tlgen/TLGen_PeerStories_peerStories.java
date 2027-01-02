// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stories;

public class TLGen_PeerStories_peerStories extends TLGen_PeerStories {
    public static final int constructor = 0x9a35e999;

    @Override
    public String getName() {
        return "peerStories";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        peer = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        if (hasFlag(flags, FLAG_0)) {
            max_read_id = stream.readInt32(exception);
        }
        stories = Vector.deserialize(stream, TL_stories.StoryItem::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt32(max_read_id);
        }
        Vector.serialize(stream, stories);
    }
}
