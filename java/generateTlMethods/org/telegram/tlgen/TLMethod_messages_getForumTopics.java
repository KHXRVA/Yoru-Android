// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_getForumTopics extends TLMethod<TLGen_messages_ForumTopics> {
    public static final int constructor = 0xc68c219a;

    private int flags;
    public TLGen_InputPeer peer;
    public String q;
    public Long icon_emoji_id;
    public Boolean closed;
    public int offset_date;
    public int offset_id;
    public int offset_topic;
    public int limit;

    @Override
    public String getName() {
        return "messages.getForumTopics";
    }

    @Override
    public TLGen_messages_ForumTopics deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_ForumTopics.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, q != null);
        flags = setFlag(flags, FLAG_1, icon_emoji_id != null);
        flags = setFlag(flags, FLAG_2, closed != null);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(q);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt64(icon_emoji_id);
        }
        if (hasFlag(flags, FLAG_2)) {
            stream.writeBool(closed);
        }
        stream.writeInt32(offset_date);
        stream.writeInt32(offset_id);
        stream.writeInt32(offset_topic);
        stream.writeInt32(limit);
    }
}
