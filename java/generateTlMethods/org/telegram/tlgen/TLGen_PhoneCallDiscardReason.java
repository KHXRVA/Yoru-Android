// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_PhoneCallDiscardReason extends TLObject {
    public String slug;

    public static TLGen_PhoneCallDiscardReason TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("PhoneCallDiscardReason", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_PhoneCallDiscardReason fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_PhoneCallDiscardReason_phoneCallDiscardReasonBusy.constructor:
                return new TLGen_PhoneCallDiscardReason_phoneCallDiscardReasonBusy();
            case TLGen_PhoneCallDiscardReason_phoneCallDiscardReasonDisconnect.constructor:
                return new TLGen_PhoneCallDiscardReason_phoneCallDiscardReasonDisconnect();
            case TLGen_PhoneCallDiscardReason_phoneCallDiscardReasonHangup.constructor:
                return new TLGen_PhoneCallDiscardReason_phoneCallDiscardReasonHangup();
            case TLGen_PhoneCallDiscardReason_phoneCallDiscardReasonMigrateConferenceCall.constructor:
                return new TLGen_PhoneCallDiscardReason_phoneCallDiscardReasonMigrateConferenceCall();
            case TLGen_PhoneCallDiscardReason_phoneCallDiscardReasonMissed.constructor:
                return new TLGen_PhoneCallDiscardReason_phoneCallDiscardReasonMissed();
        }
        return null;
    }
}
