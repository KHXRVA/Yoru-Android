// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_PhoneCallDiscardReason_phoneCallDiscardReasonDisconnect extends TLGen_PhoneCallDiscardReason {
    public static final int constructor = 0xe095c1a0;

    @Override
    public String getName() {
        return "phoneCallDiscardReasonDisconnect";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
