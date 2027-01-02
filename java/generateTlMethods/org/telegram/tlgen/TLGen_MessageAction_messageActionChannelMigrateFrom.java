// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public class TLGen_MessageAction_messageActionChannelMigrateFrom extends TLGen_MessageAction {
    public static final int constructor = 0xea3948e9;

    @Override
    public String getName() {
        return "messageActionChannelMigrateFrom";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        title = stream.readString(exception);
        chat_id = stream.readInt64(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(title);
        stream.writeInt64(chat_id);
    }
}
