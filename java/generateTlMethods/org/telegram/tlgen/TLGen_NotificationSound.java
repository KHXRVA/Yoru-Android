// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_NotificationSound extends TLObject {
    public static TLGen_NotificationSound TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("NotificationSound", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_NotificationSound fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_NotificationSound_notificationSoundDefault.constructor:
                return new TLGen_NotificationSound_notificationSoundDefault();
            case TLGen_NotificationSound_notificationSoundLocal.constructor:
                return new TLGen_NotificationSound_notificationSoundLocal();
            case TLGen_NotificationSound_notificationSoundNone.constructor:
                return new TLGen_NotificationSound_notificationSoundNone();
            case TLGen_NotificationSound_notificationSoundRingtone.constructor:
                return new TLGen_NotificationSound_notificationSoundRingtone();
        }
        return null;
    }
}
