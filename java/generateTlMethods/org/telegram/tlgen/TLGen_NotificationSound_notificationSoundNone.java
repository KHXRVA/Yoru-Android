// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_NotificationSound_notificationSoundNone extends TLGen_NotificationSound {
    public static final int constructor = 0x6f0c34df;

    @Override
    public String getName() {
        return "notificationSoundNone";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
