// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stories;

import java.util.ArrayList;

public final class TLGen_stories_StoryReactionsList extends TLObject {
    public static final int constructor = 0xaa5f789c;

    private int flags;
    public int count;
    public ArrayList<TL_stories.StoryReaction> reactions = new ArrayList<>();
    public ArrayList<TLGen_Chat> chats = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();
    public String next_offset;

    public static TLGen_stories_StoryReactionsList TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_stories_StoryReactionsList result = TLGen_stories_StoryReactionsList.constructor != constructor ? null : new TLGen_stories_StoryReactionsList();
        return TLdeserialize("stories.storyReactionsList", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "stories.storyReactionsList";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        count = stream.readInt32(exception);
        reactions = Vector.deserialize(stream, TL_stories.StoryReaction::TLdeserialize, exception);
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
        Vector.serialize(stream, reactions);
        Vector.serialize(stream, chats);
        Vector.serialize(stream, users);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(next_offset);
        }
    }
}
