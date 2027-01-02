// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Updates_updateShort extends TLGen_Updates {
    public static final int constructor = 0x78d4dec1;

    @Override
    public String getName() {
        return "updateShort";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        update = TLGen_Update.TLdeserialize(stream, stream.readInt32(exception), exception);
        date = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        update.serializeToStream(stream);
        stream.writeInt32(date);
    }
}
