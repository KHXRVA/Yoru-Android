// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateMessageID extends TLGen_Update {
    public static final int constructor = 0x4e90bfd6;

    public int id;
    public long random_id;

    @Override
    public String getName() {
        return "updateMessageID";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        id = stream.readInt32(exception);
        random_id = stream.readInt64(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(id);
        stream.writeInt64(random_id);
    }
}
