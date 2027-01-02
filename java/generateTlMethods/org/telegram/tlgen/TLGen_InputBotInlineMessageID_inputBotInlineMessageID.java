// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputBotInlineMessageID_inputBotInlineMessageID extends TLGen_InputBotInlineMessageID {
    public static final int constructor = 0x890c3d89;

    public int dc_id;
    public long id;
    public long access_hash;

    @Override
    public String getName() {
        return "inputBotInlineMessageID";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        dc_id = stream.readInt32(exception);
        id = stream.readInt64(exception);
        access_hash = stream.readInt64(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(dc_id);
        stream.writeInt64(id);
        stream.writeInt64(access_hash);
    }
}
