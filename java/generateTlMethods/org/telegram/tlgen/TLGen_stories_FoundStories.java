// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_stories_FoundStories extends TLObject {
    public static final int constructor = 0xe2de7737;

    private int flags;
    public int count;
    public ArrayList<TLGen_FoundStory> stories = new ArrayList<>();
    public String next_offset;
    public ArrayList<TLGen_Chat> chats = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();

    public static TLGen_stories_FoundStories TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_stories_FoundStories result = TLGen_stories_FoundStories.constructor != constructor ? null : new TLGen_stories_FoundStories();
        return TLdeserialize("stories.foundStories", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "stories.foundStories";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        count = stream.readInt32(exception);
        stories = Vector.deserialize(stream, TLGen_FoundStory::TLdeserialize, exception);
        if (hasFlag(flags, FLAG_0)) {
            next_offset = stream.readString(exception);
        }
        chats = Vector.deserialize(stream, TLGen_Chat::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, next_offset != null);
        stream.writeInt32(flags);
        stream.writeInt32(count);
        Vector.serialize(stream, stories);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(next_offset);
        }
        Vector.serialize(stream, chats);
        Vector.serialize(stream, users);
    }
}
