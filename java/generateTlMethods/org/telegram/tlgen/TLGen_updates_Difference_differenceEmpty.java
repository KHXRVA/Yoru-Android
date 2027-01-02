// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_updates_Difference_differenceEmpty extends TLGen_updates_Difference {
    public static final int constructor = 0x5d75a138;

    @Override
    public String getName() {
        return "updates.differenceEmpty";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        date = stream.readInt32(exception);
        seq = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(date);
        stream.writeInt32(seq);
    }
}
