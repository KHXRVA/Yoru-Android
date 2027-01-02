// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_MessageAction_messageActionTodoCompletions extends TLGen_MessageAction {
    public static final int constructor = 0xcc7c5c89;

    public ArrayList<Integer> completed = new ArrayList<>();
    public ArrayList<Integer> incompleted = new ArrayList<>();

    @Override
    public String getName() {
        return "messageActionTodoCompletions";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        completed = Vector.deserializeInt(stream, exception);
        incompleted = Vector.deserializeInt(stream, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serializeInt(stream, completed);
        Vector.serializeInt(stream, incompleted);
    }
}
