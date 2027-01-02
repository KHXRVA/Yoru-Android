// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_DefaultHistoryTTL extends TLObject {
    public static final int constructor = 0x43b46b20;

    public int period;

    public static TLGen_DefaultHistoryTTL TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_DefaultHistoryTTL result = TLGen_DefaultHistoryTTL.constructor != constructor ? null : new TLGen_DefaultHistoryTTL();
        return TLdeserialize("defaultHistoryTTL", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "defaultHistoryTTL";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        period = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(period);
    }
}
