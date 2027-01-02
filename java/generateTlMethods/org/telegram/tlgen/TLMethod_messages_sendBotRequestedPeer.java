// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_messages_sendBotRequestedPeer extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0x6c5cf2a7;

    public int flags;
    public TLGen_InputPeer peer;
    public int msg_id;
    public String webapp_req_id;
    public int button_id;
    public ArrayList<TLGen_InputPeer> requested_peers = new ArrayList<>();

    @Override
    public String getName() {
        return "messages.sendBotRequestedPeer";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, webapp_req_id != null);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt32(msg_id);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeString(webapp_req_id);
        }
        stream.writeInt32(button_id);
        Vector.serialize(stream, requested_peers);
    }
}
