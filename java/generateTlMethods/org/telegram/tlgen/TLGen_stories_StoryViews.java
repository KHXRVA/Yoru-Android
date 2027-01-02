// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_stories_StoryViews extends TLObject {
    public static final int constructor = 0xde9eed1d;

    public ArrayList<TLGen_StoryViews> views = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();

    public static TLGen_stories_StoryViews TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_stories_StoryViews result = TLGen_stories_StoryViews.constructor != constructor ? null : new TLGen_stories_StoryViews();
        return TLdeserialize("stories.storyViews", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "stories.storyViews";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        views = Vector.deserialize(stream, TLGen_StoryViews::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, views);
        Vector.serialize(stream, users);
    }
}
