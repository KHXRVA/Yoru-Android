// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

public class TLGen_stories_StoryViewsList_storyViewsList extends TLGen_stories_StoryViewsList {
    public static final int constructor = 0x59d78fc5;

    @Override
    public String getName() {
        return "stories.storyViewsList";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        count = stream.readInt32(exception);
        views_count = stream.readInt32(exception);
        forwards_count = stream.readInt32(exception);
        reactions_count = stream.readInt32(exception);
        views = Vector.deserialize(stream, TLGen_StoryView::TLdeserialize, exception);
        chats = Vector.deserialize(stream, TLGen_Chat::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
        if (hasFlag(flags, FLAG_0)) {
            next_offset = stream.readString(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        stream.writeInt32(count);
        stream.writeInt32(views_count);
        stream.writeInt32(forwards_count);
        stream.writeInt32(reactions_count);
        Vector.serialize(stream, views);
        Vector.serialize(stream, chats);
        Vector.serialize(stream, users);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(next_offset);
        }
    }
}
