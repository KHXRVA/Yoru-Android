// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_RequirementToContact_requirementToContactPaidMessages extends TLGen_RequirementToContact {
    public static final int constructor = 0xb4f67e93;

    public long stars_amount;

    @Override
    public String getName() {
        return "requirementToContactPaidMessages";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        stars_amount = stream.readInt64(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(stars_amount);
    }
}
