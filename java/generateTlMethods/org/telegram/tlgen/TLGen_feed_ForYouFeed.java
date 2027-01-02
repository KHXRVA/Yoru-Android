// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_feed_ForYouFeed extends TLObject {
    public static final int constructor = 0xbea16ebd;

    public int flags;
    public ArrayList<TLGen_FeedItem> items = new ArrayList<>();
    public ArrayList<TLGen_Chat> chats = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();
    public long recommendation_id;

    public static TLGen_feed_ForYouFeed TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_feed_ForYouFeed result = TLGen_feed_ForYouFeed.constructor != constructor ? null : new TLGen_feed_ForYouFeed();
        return TLdeserialize("feed.forYouFeed", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "feed.forYouFeed";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        items = Vector.deserialize(stream, TLGen_FeedItem::TLdeserialize, exception);
        chats = Vector.deserialize(stream, TLGen_Chat::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
        if (hasFlag(flags, FLAG_0)) {
            recommendation_id = stream.readInt64(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        Vector.serialize(stream, items);
        Vector.serialize(stream, chats);
        Vector.serialize(stream, users);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt64(recommendation_id);
        }
    }
}
