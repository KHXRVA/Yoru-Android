// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_channels_searchPosts extends TLMethod<TLGen_messages_Messages> {
    public static final int constructor = 0xf2c4f24d;

    public int flags;
    public String hashtag;
    public String query;
    public int offset_rate;
    public TLGen_InputPeer offset_peer;
    public int offset_id;
    public int limit;
    public long allow_paid_stars;

    @Override
    public String getName() {
        return "channels.searchPosts";
    }

    @Override
    public TLGen_messages_Messages deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_Messages.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, hashtag != null);
        flags = setFlag(flags, FLAG_1, query != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(hashtag);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeString(query);
        }
        stream.writeInt32(offset_rate);
        offset_peer.serializeToStream(stream);
        stream.writeInt32(offset_id);
        stream.writeInt32(limit);
        if (hasFlag(flags, FLAG_2)) {
            stream.writeInt64(allow_paid_stars);
        }
    }
}
