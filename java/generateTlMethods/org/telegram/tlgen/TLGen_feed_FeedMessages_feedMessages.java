// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_feed_FeedMessages_feedMessages extends TLGen_feed_FeedMessages {
    public static final int constructor = 0xb5704d14;

    private int flags;
    public TLGen_FeedSettings settings;
    public TLGen_FeedPosition max_position;
    public TLGen_FeedPosition min_position;
    public TLGen_FeedPosition read_max_position;
    public ArrayList<TLRPC.Message> messages = new ArrayList<>();
    public ArrayList<TLGen_Chat> chats = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();

    @Override
    public String getName() {
        return "feed.feedMessages";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        settings = TLGen_FeedSettings.TLdeserialize(stream, stream.readInt32(exception), exception);
        if (hasFlag(flags, FLAG_0)) {
            max_position = TLGen_FeedPosition.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            min_position = TLGen_FeedPosition.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            read_max_position = TLGen_FeedPosition.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        messages = Vector.deserialize(stream, TLRPC.Message::TLdeserialize, exception);
        chats = Vector.deserialize(stream, TLGen_Chat::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, max_position != null);
        flags = setFlag(flags, FLAG_1, min_position != null);
        flags = setFlag(flags, FLAG_2, read_max_position != null);
        stream.writeInt32(flags);
        settings.serializeToStream(stream);
        if (hasFlag(flags, FLAG_0)) {
            max_position.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_1)) {
            min_position.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_2)) {
            read_max_position.serializeToStream(stream);
        }
        Vector.serialize(stream, messages);
        Vector.serialize(stream, chats);
        Vector.serialize(stream, users);
    }
}
