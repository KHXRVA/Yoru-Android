// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public class TLGen_Chat_chatEmpty extends TLGen_Chat {
    public static final int constructor = 0x29562865;

    {
        title = "DELETED";
    }

    @Override
    public String getName() {
        return "chatEmpty";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        id = stream.readInt64(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(id);
    }
}
