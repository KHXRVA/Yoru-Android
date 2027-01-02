// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_PrepaidGiveaway_prepaidGiveaway extends TLGen_PrepaidGiveaway {
    public static final int constructor = 0xb2539d54;

    public int months;
    public int date;

    @Override
    public String getName() {
        return "prepaidGiveaway";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        id = stream.readInt64(exception);
        months = stream.readInt32(exception);
        quantity = stream.readInt32(exception);
        date = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(id);
        stream.writeInt32(months);
        stream.writeInt32(quantity);
        stream.writeInt32(date);
    }
}
