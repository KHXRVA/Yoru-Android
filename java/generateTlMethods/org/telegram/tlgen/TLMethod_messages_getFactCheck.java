// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_messages_getFactCheck extends TLMethod<Vector<TLGen_FactCheck>> {
    public static final int constructor = 0xb9cdc5ee;

    public TLGen_InputPeer peer;
    public ArrayList<Integer> msg_id = new ArrayList<>();

    @Override
    public String getName() {
        return "messages.getFactCheck";
    }

    @Override
    public Vector<TLGen_FactCheck> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return Vector.TLDeserialize(stream, constructor, exception, TLGen_FactCheck::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        Vector.serializeInt(stream, msg_id);
    }
}
