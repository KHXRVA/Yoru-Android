// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputMessage_inputMessageCallbackQuery extends TLGen_InputMessage {
    public static final int constructor = 0xacfa1a7e;

    public int id;
    public long query_id;

    @Override
    public String getName() {
        return "inputMessageCallbackQuery";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        id = stream.readInt32(exception);
        query_id = stream.readInt64(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(id);
        stream.writeInt64(query_id);
    }
}
