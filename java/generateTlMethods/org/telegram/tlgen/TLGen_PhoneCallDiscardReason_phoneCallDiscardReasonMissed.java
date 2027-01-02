// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_PhoneCallDiscardReason_phoneCallDiscardReasonMissed extends TLGen_PhoneCallDiscardReason {
    public static final int constructor = 0x85e42301;

    @Override
    public String getName() {
        return "phoneCallDiscardReasonMissed";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
