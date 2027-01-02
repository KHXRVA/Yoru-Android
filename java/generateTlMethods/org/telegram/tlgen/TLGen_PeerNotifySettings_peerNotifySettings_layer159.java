// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;

final class TLGen_PeerNotifySettings_peerNotifySettings_layer159 extends TLGen_PeerNotifySettings_peerNotifySettings {
    public static final int constructor = 0xa83b0426;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        flags &= ~(FLAG_6 | FLAG_7 | FLAG_8 | FLAG_9 | FLAG_10);
        if (hasFlag(flags, FLAG_0)) {
            show_previews = stream.readBool(exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            silent = stream.readBool(exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            mute_until = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_3)) {
            ios_sound = TLGen_NotificationSound.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_4)) {
            android_sound = TLGen_NotificationSound.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_5)) {
            other_sound = TLGen_NotificationSound.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }
}
