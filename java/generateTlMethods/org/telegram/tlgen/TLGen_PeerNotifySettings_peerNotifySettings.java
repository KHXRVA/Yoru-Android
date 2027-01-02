// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public class TLGen_PeerNotifySettings_peerNotifySettings extends TLGen_PeerNotifySettings {
    public static final int constructor = 0x99622c0c;

    @Override
    public String getName() {
        return "peerNotifySettings";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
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
        if (hasFlag(flags, FLAG_6)) {
            stories_muted = stream.readBool(exception);
        }
        if (hasFlag(flags, FLAG_7)) {
            stories_hide_sender = stream.readBool(exception);
        }
        if (hasFlag(flags, FLAG_8)) {
            stories_ios_sound = TLGen_NotificationSound.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_9)) {
            stories_android_sound = TLGen_NotificationSound.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_10)) {
            stories_other_sound = TLGen_NotificationSound.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeBool(show_previews);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeBool(silent);
        }
        if (hasFlag(flags, FLAG_2)) {
            stream.writeInt32(mute_until);
        }
        if (hasFlag(flags, FLAG_3)) {
            ios_sound.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_4)) {
            android_sound.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_5)) {
            other_sound.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_6)) {
            stream.writeBool(stories_muted);
        }
        if (hasFlag(flags, FLAG_7)) {
            stream.writeBool(stories_hide_sender);
        }
        if (hasFlag(flags, FLAG_8)) {
            stories_ios_sound.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_9)) {
            stories_android_sound.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_10)) {
            stories_other_sound.serializeToStream(stream);
        }
    }
}
