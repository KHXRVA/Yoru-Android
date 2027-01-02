// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_MessageAction_messageActionTodoAppendTasks extends TLGen_MessageAction {
    public static final int constructor = 0xc7edbc83;

    public ArrayList<TLGen_TodoItem> list = new ArrayList<>();

    @Override
    public String getName() {
        return "messageActionTodoAppendTasks";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        list = Vector.deserialize(stream, TLGen_TodoItem::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, list);
    }
}
