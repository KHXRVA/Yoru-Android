// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;

final class TLGen_GroupCallParticipant_groupCallParticipant_layer216 extends TLGen_GroupCallParticipant_groupCallParticipant {
    public static final int constructor = 0xeba636fe;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        flags &= ~FLAG_16;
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
    }
}
