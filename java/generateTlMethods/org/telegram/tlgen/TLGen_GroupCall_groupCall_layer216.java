// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;

final class TLGen_GroupCall_groupCall_layer216 extends TLGen_GroupCall_groupCall {
    public static final int constructor = 0x553b0ba1;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        flags &= ~(FLAG_20 | FLAG_21);
        join_muted = hasFlag(flags, FLAG_1);
        can_change_join_muted = hasFlag(flags, FLAG_2);
        join_date_asc = hasFlag(flags, FLAG_6);
        schedule_start_subscribed = hasFlag(flags, FLAG_8);
        can_start_video = hasFlag(flags, FLAG_9);
        record_video_active = hasFlag(flags, FLAG_11);
        rtmp_stream = hasFlag(flags, FLAG_12);
        listeners_hidden = hasFlag(flags, FLAG_13);
        conference = hasFlag(flags, FLAG_14);
        creator = hasFlag(flags, FLAG_15);
        messages_enabled = hasFlag(flags, FLAG_17);
        can_change_messages_enabled = hasFlag(flags, FLAG_18);
        min = hasFlag(flags, FLAG_19);
        id = stream.readInt64(exception);
        access_hash = stream.readInt64(exception);
        participants_count = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_3)) {
            title = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_4)) {
            stream_dc_id = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_5)) {
            record_start_date = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_7)) {
            schedule_date = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_10)) {
            unmuted_video_count = stream.readInt32(exception);
        }
        unmuted_video_limit = stream.readInt32(exception);
        version = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_16)) {
            invite_link = stream.readString(exception);
        }
    }
}
