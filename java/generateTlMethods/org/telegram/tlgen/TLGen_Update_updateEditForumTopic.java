// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateEditForumTopic extends TLGen_Update {
    public static final int constructor = 0x2366665c;

    public int flags;
    public TLGen_Peer peer;
    public int topic_id;
    public String title;
    public long icon_emoji_id;
    public boolean closed;
    public boolean hidden;

    @Override
    public String getName() {
        return "updateEditForumTopic";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        peer = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        topic_id = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_0)) {
            title = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            icon_emoji_id = stream.readInt64(exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            closed = stream.readBool(exception);
        }
        if (hasFlag(flags, FLAG_3)) {
            hidden = stream.readBool(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, title != null);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        stream.writeInt32(topic_id);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(title);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt64(icon_emoji_id);
        }
        if (hasFlag(flags, FLAG_2)) {
            stream.writeBool(closed);
        }
        if (hasFlag(flags, FLAG_3)) {
            stream.writeBool(hidden);
        }
    }
}
