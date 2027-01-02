// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_InputPeerNotifySettings extends TLObject {
    public static final int constructor = 0xcacb6ae2;

    public int flags;
    public boolean show_previews;
    public boolean silent;
    public int mute_until;
    public TLGen_NotificationSound sound;
    public boolean stories_muted;
    public boolean stories_hide_sender;
    public TLGen_NotificationSound stories_sound;

    public static TLGen_InputPeerNotifySettings TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_InputPeerNotifySettings result = TLGen_InputPeerNotifySettings.constructor != constructor ? null : new TLGen_InputPeerNotifySettings();
        return TLdeserialize("inputPeerNotifySettings", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "inputPeerNotifySettings";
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
            sound = TLGen_NotificationSound.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_6)) {
            stories_muted = stream.readBool(exception);
        }
        if (hasFlag(flags, FLAG_7)) {
            stories_hide_sender = stream.readBool(exception);
        }
        if (hasFlag(flags, FLAG_8)) {
            stories_sound = TLGen_NotificationSound.TLdeserialize(stream, stream.readInt32(exception), exception);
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
            sound.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_6)) {
            stream.writeBool(stories_muted);
        }
        if (hasFlag(flags, FLAG_7)) {
            stream.writeBool(stories_hide_sender);
        }
        if (hasFlag(flags, FLAG_8)) {
            stories_sound.serializeToStream(stream);
        }
    }
}
