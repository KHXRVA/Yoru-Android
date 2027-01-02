// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_PhoneCallDiscardReason_phoneCallDiscardReasonMigrateConferenceCall extends TLGen_PhoneCallDiscardReason {
    public static final int constructor = 0x9fbbf1f7;

    @Override
    public String getName() {
        return "phoneCallDiscardReasonMigrateConferenceCall";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        slug = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(slug);
    }
}
