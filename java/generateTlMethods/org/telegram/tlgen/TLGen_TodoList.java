// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_TodoList extends TLObject {
    public static final int constructor = 0x49b92a26;

    private int flags;
    public boolean others_can_append;
    public boolean others_can_complete;
    public TLRPC.TL_textWithEntities title;
    public ArrayList<TLGen_TodoItem> list = new ArrayList<>();

    public static TLGen_TodoList TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_TodoList result = TLGen_TodoList.constructor != constructor ? null : new TLGen_TodoList();
        return TLdeserialize("todoList", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "todoList";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        others_can_append = hasFlag(flags, FLAG_0);
        others_can_complete = hasFlag(flags, FLAG_1);
        title = TLRPC.TL_textWithEntities.TLdeserialize(stream, stream.readInt32(exception), exception);
        list = Vector.deserialize(stream, TLGen_TodoItem::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, others_can_append);
        flags = setFlag(flags, FLAG_1, others_can_complete);
        stream.writeInt32(flags);
        title.serializeToStream(stream);
        Vector.serialize(stream, list);
    }
}
