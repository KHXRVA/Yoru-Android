// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_stories_PeerStories extends TLObject {
    public static final int constructor = 0xcae68768;

    public TLGen_PeerStories stories;
    public ArrayList<TLGen_Chat> chats = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();

    public static TLGen_stories_PeerStories TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_stories_PeerStories result = TLGen_stories_PeerStories.constructor != constructor ? null : new TLGen_stories_PeerStories();
        return TLdeserialize("stories.peerStories", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "stories.peerStories";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        stories = TLGen_PeerStories.TLdeserialize(stream, stream.readInt32(exception), exception);
        chats = Vector.deserialize(stream, TLGen_Chat::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stories.serializeToStream(stream);
        Vector.serialize(stream, chats);
        Vector.serialize(stream, users);
    }
}
