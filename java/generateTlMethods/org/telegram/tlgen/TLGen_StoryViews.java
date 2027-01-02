// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

import java.util.ArrayList;

public abstract class TLGen_StoryViews extends TLObject {
    public boolean has_viewers;
    public int views_count;
    public int forwards_count;
    public ArrayList<TLRPC.ReactionCount> reactions = new ArrayList<>();
    public int reactions_count;
    public ArrayList<Long> recent_viewers = new ArrayList<>();

    public static TLGen_StoryViews TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("StoryViews", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_StoryViews fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_StoryViews_storyViews.constructor:
                return new TLGen_StoryViews_storyViews();
            case TLGen_StoryViews_storyViews_layer163.constructor:
                return new TLGen_StoryViews_storyViews_layer163();
            case TLGen_StoryViews_storyViews_layer160.constructor:
                return new TLGen_StoryViews_storyViews_layer160();
        }
        return null;
    }
}
