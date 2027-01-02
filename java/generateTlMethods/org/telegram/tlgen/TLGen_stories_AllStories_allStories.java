// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_stories_AllStories_allStories extends TLGen_stories_AllStories {
    public static final int constructor = 0x6efc5e81;

    private int flags;
    public boolean has_more;
    public int count;
    public String state;
    public ArrayList<TLGen_PeerStories> peer_stories = new ArrayList<>();
    public ArrayList<TLGen_Chat> chats = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();
    public TLGen_StoriesStealthMode stealth_mode;

    @Override
    public String getName() {
        return "stories.allStories";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        has_more = hasFlag(flags, FLAG_0);
        count = stream.readInt32(exception);
        state = stream.readString(exception);
        peer_stories = Vector.deserialize(stream, TLGen_PeerStories::TLdeserialize, exception);
        chats = Vector.deserialize(stream, TLGen_Chat::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
        stealth_mode = TLGen_StoriesStealthMode.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, has_more);
        stream.writeInt32(flags);
        stream.writeInt32(count);
        stream.writeString(state);
        Vector.serialize(stream, peer_stories);
        Vector.serialize(stream, chats);
        Vector.serialize(stream, users);
        stealth_mode.serializeToStream(stream);
    }
}
