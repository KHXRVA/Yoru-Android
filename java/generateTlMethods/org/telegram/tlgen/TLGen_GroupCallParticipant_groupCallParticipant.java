// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public class TLGen_GroupCallParticipant_groupCallParticipant extends TLGen_GroupCallParticipant {
    public static final int constructor = 0x2a3dc7ac;

    @Override
    public String getName() {
        return "groupCallParticipant";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        muted = hasFlag(flags, FLAG_0);
        left = hasFlag(flags, FLAG_1);
        can_self_unmute = hasFlag(flags, FLAG_2);
        just_joined = hasFlag(flags, FLAG_4);
        versioned = hasFlag(flags, FLAG_5);
        min = hasFlag(flags, FLAG_8);
        muted_by_you = hasFlag(flags, FLAG_9);
        volume_by_admin = hasFlag(flags, FLAG_10);
        self = hasFlag(flags, FLAG_12);
        video_joined = hasFlag(flags, FLAG_15);
        peer = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        date = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_3)) {
            active_date = stream.readInt32(exception);
        }
        source = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_7)) {
            volume = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_11)) {
            about = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_13)) {
            raise_hand_rating = stream.readInt64(exception);
        }
        if (hasFlag(flags, FLAG_6)) {
            video = TLGen_GroupCallParticipantVideo.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_14)) {
            presentation = TLGen_GroupCallParticipantVideo.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_16)) {
            paid_stars_total = stream.readInt64(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, muted);
        flags = setFlag(flags, FLAG_1, left);
        flags = setFlag(flags, FLAG_2, can_self_unmute);
        flags = setFlag(flags, FLAG_4, just_joined);
        flags = setFlag(flags, FLAG_5, versioned);
        flags = setFlag(flags, FLAG_8, min);
        flags = setFlag(flags, FLAG_9, muted_by_you);
        flags = setFlag(flags, FLAG_10, volume_by_admin);
        flags = setFlag(flags, FLAG_12, self);
        flags = setFlag(flags, FLAG_15, video_joined);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        stream.writeInt32(date);
        if (hasFlag(flags, FLAG_3)) {
            stream.writeInt32(active_date);
        }
        stream.writeInt32(source);
        if (hasFlag(flags, FLAG_7)) {
            stream.writeInt32(volume);
        }
        if (hasFlag(flags, FLAG_11)) {
            stream.writeString(about);
        }
        if (hasFlag(flags, FLAG_13)) {
            stream.writeInt64(raise_hand_rating);
        }
        if (hasFlag(flags, FLAG_6)) {
            video.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_14)) {
            presentation.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_16)) {
            stream.writeInt64(paid_stars_total);
        }
    }
}
