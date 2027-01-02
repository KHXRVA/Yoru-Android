// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_feed_HiddenChannels extends TLObject {
    public static final int constructor = 0xa5c48fa;

    public int count;
    public ArrayList<TLGen_feed_HiddenChannel> items = new ArrayList<>();
    public ArrayList<TLGen_Chat> chats = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();
    public String next_offset;

    public static TLGen_feed_HiddenChannels TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_feed_HiddenChannels result = TLGen_feed_HiddenChannels.constructor != constructor ? null : new TLGen_feed_HiddenChannels();
        return TLdeserialize("feed.hiddenChannels", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "feed.hiddenChannels";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        count = stream.readInt32(exception);
        items = Vector.deserialize(stream, TLGen_feed_HiddenChannel::TLdeserialize, exception);
        chats = Vector.deserialize(stream, TLGen_Chat::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
        next_offset = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(count);
        Vector.serialize(stream, items);
        Vector.serialize(stream, chats);
        Vector.serialize(stream, users);
        stream.writeString(next_offset);
    }
}
