// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_createForumTopic extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0x2f98c3d5;

    public int flags;
    public boolean title_missing;
    public TLGen_InputPeer peer;
    public String title;
    public int icon_color;
    public long icon_emoji_id;
    public long random_id;
    public TLGen_InputPeer send_as;

    @Override
    public String getName() {
        return "messages.createForumTopic";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_4, title_missing);
        flags = setFlag(flags, FLAG_2, send_as != null);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        stream.writeString(title);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt32(icon_color);
        }
        if (hasFlag(flags, FLAG_3)) {
            stream.writeInt64(icon_emoji_id);
        }
        stream.writeInt64(random_id);
        if (hasFlag(flags, FLAG_2)) {
            send_as.serializeToStream(stream);
        }
    }
}
