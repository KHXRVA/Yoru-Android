// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_PhoneCallDiscardReason_phoneCallDiscardReasonBusy extends TLGen_PhoneCallDiscardReason {
    public static final int constructor = 0xfaf7e8c9;

    @Override
    public String getName() {
        return "phoneCallDiscardReasonBusy";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
