// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_MessageAction_messageActionManagedBotCreated extends TLGen_MessageAction {
    public static final int constructor = 0x16605e3e;

    public long bot_id;

    @Override
    public String getName() {
        return "messageActionManagedBotCreated";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        bot_id = stream.readInt64(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(bot_id);
    }
}
