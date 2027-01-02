// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputSavedStarGift_inputSavedStarGiftUser extends TLGen_InputSavedStarGift {
    public static final int constructor = 0x69279795;

    public int msg_id;

    @Override
    public String getName() {
        return "inputSavedStarGiftUser";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        msg_id = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(msg_id);
    }
}
