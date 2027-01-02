// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_messages_toggleTodoCompleted extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0xd3e03124;

    public TLGen_InputPeer peer;
    public int msg_id;
    public ArrayList<Integer> completed = new ArrayList<>();
    public ArrayList<Integer> incompleted = new ArrayList<>();

    @Override
    public String getName() {
        return "messages.toggleTodoCompleted";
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
        Vector.serializeInt(stream, completed);
        Vector.serializeInt(stream, incompleted);
    }
}
