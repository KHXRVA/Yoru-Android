// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_NotificationSound_notificationSoundDefault extends TLGen_NotificationSound {
    public static final int constructor = 0x97e8bebe;

    @Override
    public String getName() {
        return "notificationSoundDefault";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
