// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_PhoneCallDiscardReason_phoneCallDiscardReasonHangup extends TLGen_PhoneCallDiscardReason {
    public static final int constructor = 0x57adc690;

    @Override
    public String getName() {
        return "phoneCallDiscardReasonHangup";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
