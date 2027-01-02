// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_StoryFwdHeader extends TLObject {
    public static final int constructor = 0xb826e150;

    public int flags;
    public boolean modified;
    public TLGen_Peer from;
    public String from_name;
    public int story_id;

    public static TLGen_StoryFwdHeader TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_StoryFwdHeader result = TLGen_StoryFwdHeader.constructor != constructor ? null : new TLGen_StoryFwdHeader();
        return TLdeserialize("storyFwdHeader", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "storyFwdHeader";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        modified = hasFlag(flags, FLAG_3);
        if (hasFlag(flags, FLAG_0)) {
            from = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            from_name = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            story_id = stream.readInt32(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_3, modified);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            from.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeString(from_name);
        }
        if (hasFlag(flags, FLAG_2)) {
            stream.writeInt32(story_id);
        }
    }
}
