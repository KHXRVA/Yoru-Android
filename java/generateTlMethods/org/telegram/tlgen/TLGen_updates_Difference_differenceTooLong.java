// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_updates_Difference_differenceTooLong extends TLGen_updates_Difference {
    public static final int constructor = 0x4afe8f6d;

    @Override
    public String getName() {
        return "updates.differenceTooLong";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        pts = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(pts);
    }
}
