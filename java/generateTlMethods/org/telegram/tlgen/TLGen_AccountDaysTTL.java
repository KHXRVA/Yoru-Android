// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_AccountDaysTTL extends TLObject {
    public static final int constructor = 0xb8d0afdf;

    public int days;

    public static TLGen_AccountDaysTTL TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_AccountDaysTTL result = TLGen_AccountDaysTTL.constructor != constructor ? null : new TLGen_AccountDaysTTL();
        return TLdeserialize("accountDaysTTL", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "accountDaysTTL";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        days = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(days);
    }
}
