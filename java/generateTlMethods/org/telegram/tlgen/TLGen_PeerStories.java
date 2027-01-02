// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;

import java.util.ArrayList;

public abstract class TLGen_PeerStories extends TLObject {
    public int flags;
    public TLGen_Peer peer;
    public int max_read_id;
    public ArrayList<TL_stories.StoryItem> stories = new ArrayList<>();
    public boolean checkedExpired;

    public static TLGen_PeerStories TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("PeerStories", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_PeerStories fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_PeerStories_peerStories.constructor:
                return new TLGen_PeerStories_peerStories();
            case TL_stories.TL_peerStories_layer162.constructor:
                return new TL_stories.TL_peerStories_layer162();
        }
        return null;
    }
}
