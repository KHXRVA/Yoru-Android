// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_messages_appendTodoList extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0x21a61057;

    public TLGen_InputPeer peer;
    public int msg_id;
    public ArrayList<TLGen_TodoItem> list = new ArrayList<>();

    @Override
    public String getName() {
        return "messages.appendTodoList";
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
        Vector.serialize(stream, list);
    }
}
