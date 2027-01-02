// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_messages_getSearchCounters extends TLMethod<Vector<TLGen_messages_SearchCounter>> {
    public static final int constructor = 0x1bbcf300;

    public int flags;
    public TLGen_InputPeer peer;
    public TLGen_InputPeer saved_peer_id;
    public int top_msg_id;
    public ArrayList<TLGen_MessagesFilter> filters = new ArrayList<>();

    @Override
    public String getName() {
        return "messages.getSearchCounters";
    }

    @Override
    public Vector<TLGen_messages_SearchCounter> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return Vector.TLDeserialize(stream, constructor, exception, TLGen_messages_SearchCounter::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_2, saved_peer_id != null);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        if (hasFlag(flags, FLAG_2)) {
            saved_peer_id.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt32(top_msg_id);
        }
        Vector.serialize(stream, filters);
    }
}
