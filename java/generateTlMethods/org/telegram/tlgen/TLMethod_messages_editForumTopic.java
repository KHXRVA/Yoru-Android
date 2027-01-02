// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_editForumTopic extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0xcecc1134;

    public int flags;
    public TLGen_InputPeer peer;
    public int topic_id;
    public String title;
    public long icon_emoji_id;
    public boolean closed;
    public boolean hidden;

    @Override
    public String getName() {
        return "messages.editForumTopic";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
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
