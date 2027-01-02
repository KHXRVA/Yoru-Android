// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;

import java.util.ArrayList;

public abstract class TLGen_stories_StoryViewsList extends TLObject {
    public int flags;
    public int count;
    public int views_count;
    public int forwards_count;
    public int reactions_count;
    public ArrayList<TLGen_StoryView> views = new ArrayList<>();
    public ArrayList<TLGen_Chat> chats = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();
    public String next_offset = "";

    public static TLGen_stories_StoryViewsList TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("stories.StoryViewsList", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_stories_StoryViewsList fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_stories_StoryViewsList_storyViewsList.constructor:
                return new TLGen_stories_StoryViewsList_storyViewsList();
            case TL_stories.TL_storyViewsList_layer167.constructor:
                return new TL_stories.TL_storyViewsList_layer167();
        }
        return null;
    }
}
