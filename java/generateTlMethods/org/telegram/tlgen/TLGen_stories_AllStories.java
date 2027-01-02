// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_stories_AllStories extends TLObject {
    public static TLGen_stories_AllStories TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("stories.AllStories", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_stories_AllStories fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_stories_AllStories_allStories.constructor:
                return new TLGen_stories_AllStories_allStories();
            case TLGen_stories_AllStories_allStoriesNotModified.constructor:
                return new TLGen_stories_AllStories_allStoriesNotModified();
        }
        return null;
    }
}
