// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_StarGiftAttributeRarity_starGiftAttributeRarity extends TLGen_StarGiftAttributeRarity {
    public static final int constructor = 0x36437737;

    public int permille;

    @Override
    public String getName() {
        return "starGiftAttributeRarity";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        permille = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(permille);
    }
}
