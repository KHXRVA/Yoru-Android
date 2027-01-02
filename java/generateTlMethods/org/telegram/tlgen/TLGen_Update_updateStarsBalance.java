// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.tl.TL_stars;

public final class TLGen_Update_updateStarsBalance extends TLGen_Update {
    public static final int constructor = 0x4e80a379;

    public TL_stars.StarsAmount balance;

    @Override
    public String getName() {
        return "updateStarsBalance";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        balance = TL_stars.StarsAmount.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        balance.serializeToStream(stream);
    }
}
