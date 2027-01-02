// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_NotificationSound_notificationSoundLocal extends TLGen_NotificationSound {
    public static final int constructor = 0x830b9ae4;

    public String title;
    public String data;

    @Override
    public String getName() {
        return "notificationSoundLocal";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        title = stream.readString(exception);
        data = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(title);
        stream.writeString(data);
    }
}
