// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_StarGiftAttributeId_starGiftAttributeIdBackdrop extends TLGen_StarGiftAttributeId {
    public static final int constructor = 0x1f01c757;

    @Override
    public String getName() {
        return "starGiftAttributeIdBackdrop";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        backdrop_id = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(backdrop_id);
    }
}
