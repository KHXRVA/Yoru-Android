// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stories;

import java.util.ArrayList;

public final class TLGen_stories_Stories extends TLObject {
    public static final int constructor = 0x63c3dd0a;

    private int flags;
    public int count;
    public ArrayList<TL_stories.StoryItem> stories = new ArrayList<>();
    public ArrayList<Integer> pinned_to_top = new ArrayList<>();
    public ArrayList<TLGen_Chat> chats = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();

    public static TLGen_stories_Stories TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_stories_Stories result = TLGen_stories_Stories.constructor != constructor ? null : new TLGen_stories_Stories();
        return TLdeserialize("stories.stories", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "stories.stories";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        count = stream.readInt32(exception);
        stories = Vector.deserialize(stream, TL_stories.StoryItem::TLdeserialize, exception);
        if (hasFlag(flags, FLAG_0)) {
            pinned_to_top = Vector.deserializeInt(stream, exception);
        }
        chats = Vector.deserialize(stream, TLGen_Chat::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        stream.writeInt32(count);
        Vector.serialize(stream, stories);
        if (hasFlag(flags, FLAG_0)) {
            Vector.serializeInt(stream, pinned_to_top);
        }
        Vector.serialize(stream, chats);
        Vector.serialize(stream, users);
    }
}
