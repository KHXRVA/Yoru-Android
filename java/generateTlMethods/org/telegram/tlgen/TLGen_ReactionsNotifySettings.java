// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_ReactionsNotifySettings extends TLObject {
    public static final int constructor = 0x71e4ea58;

    public int flags;
    public TLGen_ReactionNotificationsFrom messages_notify_from;
    public TLGen_ReactionNotificationsFrom stories_notify_from;
    public TLGen_ReactionNotificationsFrom poll_votes_notify_from;
    public TLGen_NotificationSound sound;
    public boolean show_previews;

    public static TLGen_ReactionsNotifySettings TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_ReactionsNotifySettings result = TLGen_ReactionsNotifySettings.constructor != constructor ? null : new TLGen_ReactionsNotifySettings();
        return TLdeserialize("reactionsNotifySettings", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "reactionsNotifySettings";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_0)) {
            messages_notify_from = TLGen_ReactionNotificationsFrom.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            stories_notify_from = TLGen_ReactionNotificationsFrom.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            poll_votes_notify_from = TLGen_ReactionNotificationsFrom.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        sound = TLGen_NotificationSound.TLdeserialize(stream, stream.readInt32(exception), exception);
        show_previews = stream.readBool(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            messages_notify_from.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_1)) {
            stories_notify_from.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_2)) {
            poll_votes_notify_from.serializeToStream(stream);
        }
        sound.serializeToStream(stream);
        stream.writeBool(show_previews);
    }
}
