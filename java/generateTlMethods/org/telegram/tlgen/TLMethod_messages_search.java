// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_messages_search extends TLMethod<TLGen_messages_Messages> {
    public static final int constructor = 0x29ee847a;

    public int flags;
    public TLGen_InputPeer peer;
    public String q;
    public TLGen_InputPeer from_id;
    public TLGen_InputPeer saved_peer_id;
    public ArrayList<TLRPC.Reaction> saved_reaction = new ArrayList<>();
    public int top_msg_id;
    public TLGen_MessagesFilter filter;
    public int min_date;
    public int max_date;
    public int offset_id;
    public int add_offset;
    public int limit;
    public int max_id;
    public int min_id;
    public long hash;

    @Override
    public String getName() {
        return "messages.search";
    }

    @Override
    public TLGen_messages_Messages deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_Messages.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, from_id != null);
        flags = setFlag(flags, FLAG_2, saved_peer_id != null);
        flags = setFlag(flags, FLAG_3, saved_reaction != null);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        stream.writeString(q);
        if (hasFlag(flags, FLAG_0)) {
            from_id.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_2)) {
            saved_peer_id.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_3)) {
            Vector.serialize(stream, saved_reaction);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt32(top_msg_id);
        }
        filter.serializeToStream(stream);
        stream.writeInt32(min_date);
        stream.writeInt32(max_date);
        stream.writeInt32(offset_id);
        stream.writeInt32(add_offset);
        stream.writeInt32(limit);
        stream.writeInt32(max_id);
        stream.writeInt32(min_id);
        stream.writeInt64(hash);
    }
}
