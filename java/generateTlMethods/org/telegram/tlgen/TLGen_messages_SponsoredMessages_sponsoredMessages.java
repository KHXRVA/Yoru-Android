// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

public class TLGen_messages_SponsoredMessages_sponsoredMessages extends TLGen_messages_SponsoredMessages {
    public static final int constructor = 0x9aa4ce9f;

    public int start_delay;
    public int between_delay;

    @Override
    public String getName() {
        return "messages.sponsoredMessages";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_0)) {
            posts_between = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            start_delay = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            between_delay = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_3)) {
            first_after_posts = stream.readInt32(exception);
        }
        messages = Vector.deserialize(stream, TLGen_SponsoredMessage::TLdeserialize, exception);
        chats = Vector.deserialize(stream, TLGen_Chat::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt32(posts_between);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt32(start_delay);
        }
        if (hasFlag(flags, FLAG_2)) {
            stream.writeInt32(between_delay);
        }
        if (hasFlag(flags, FLAG_3)) {
            stream.writeInt32(first_after_posts);
        }
        Vector.serialize(stream, messages);
        Vector.serialize(stream, chats);
        Vector.serialize(stream, users);
    }
}
