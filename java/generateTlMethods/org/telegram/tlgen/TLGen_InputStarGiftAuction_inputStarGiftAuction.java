// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputStarGiftAuction_inputStarGiftAuction extends TLGen_InputStarGiftAuction {
    public static final int constructor = 0x2e16c98;

    public long gift_id;

    @Override
    public String getName() {
        return "inputStarGiftAuction";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        gift_id = stream.readInt64(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(gift_id);
    }
}
