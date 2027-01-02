// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_messages_sendVote extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0x10ea6184;

    public TLGen_InputPeer peer;
    public int msg_id;
    public ArrayList<byte[]> options = new ArrayList<>();

    @Override
    public String getName() {
        return "messages.sendVote";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        stream.writeInt32(msg_id);
        Vector.serializeByteArray(stream, options);
    }
}
