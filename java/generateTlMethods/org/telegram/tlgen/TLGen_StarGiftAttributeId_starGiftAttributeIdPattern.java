// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_StarGiftAttributeId_starGiftAttributeIdPattern extends TLGen_StarGiftAttributeId {
    public static final int constructor = 0x4a162433;

    @Override
    public String getName() {
        return "starGiftAttributeIdPattern";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        document_id = stream.readInt64(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(document_id);
    }
}
