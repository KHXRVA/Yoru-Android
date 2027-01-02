// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_NotificationSound_notificationSoundRingtone extends TLGen_NotificationSound {
    public static final int constructor = 0xff6c8049;

    public long id;

    @Override
    public String getName() {
        return "notificationSoundRingtone";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        id = stream.readInt64(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(id);
    }
}
