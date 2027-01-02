// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_messages_sendReaction extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0xd30d78d4;

    public int flags;
    public boolean big;
    public boolean add_to_recent;
    public TLGen_InputPeer peer;
    public int msg_id;
    public ArrayList<TLRPC.Reaction> reaction = new ArrayList<>();

    @Override
    public String getName() {
        return "messages.sendReaction";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, big);
        flags = setFlag(flags, FLAG_2, add_to_recent);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        stream.writeInt32(msg_id);
        if (hasFlag(flags, FLAG_0)) {
            Vector.serialize(stream, reaction);
        }
    }
}
