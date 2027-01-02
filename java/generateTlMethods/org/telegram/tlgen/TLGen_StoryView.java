// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

public abstract class TLGen_StoryView extends TLObject {
    public boolean blocked;
    public boolean blocked_my_stories_from;
    public long user_id;
    public int date;
    public TLRPC.Reaction reaction;
    public TLRPC.Message message;
    public TLGen_Peer peer_id;
    public TL_stories.StoryItem story;

    public static TLGen_StoryView TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("StoryView", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_StoryView fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_StoryView_storyView.constructor:
                return new TLGen_StoryView_storyView();
            case TLGen_StoryView_storyViewPublicForward.constructor:
                return new TLGen_StoryView_storyViewPublicForward();
            case TLGen_StoryView_storyViewPublicRepost.constructor:
                return new TLGen_StoryView_storyViewPublicRepost();
        }
        return null;
    }
}
