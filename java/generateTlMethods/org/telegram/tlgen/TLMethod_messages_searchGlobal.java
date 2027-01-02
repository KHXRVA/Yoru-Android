// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_searchGlobal extends TLMethod<TLGen_messages_Messages> {
    public static final int constructor = 0x6126a43c;

    public int flags;
    public boolean broadcasts_only;
    public boolean groups_only;
    public boolean users_only;
    public int folder_id;
    public TLGen_InputChannel community;
    public String q;
    public TLGen_MessagesFilter filter;
    public int min_date;
    public int max_date;
    public int offset_rate;
    public TLGen_InputPeer offset_peer;
    public int offset_id;
    public int limit;

    @Override
    public String getName() {
        return "messages.searchGlobal";
    }

    @Override
    public TLGen_messages_Messages deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_Messages.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, broadcasts_only);
        flags = setFlag(flags, FLAG_2, groups_only);
        flags = setFlag(flags, FLAG_3, users_only);
        flags = setFlag(flags, FLAG_4, community != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt32(folder_id);
        }
        if (hasFlag(flags, FLAG_4)) {
            community.serializeToStream(stream);
        }
        stream.writeString(q);
        filter.serializeToStream(stream);
        stream.writeInt32(min_date);
        stream.writeInt32(max_date);
        stream.writeInt32(offset_rate);
        offset_peer.serializeToStream(stream);
        stream.writeInt32(offset_id);
        stream.writeInt32(limit);
    }
}
