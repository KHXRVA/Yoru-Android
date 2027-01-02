// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public class TLGen_GroupCall_groupCall extends TLGen_GroupCall {
    public static final int constructor = 0xefb2b617;

    public boolean listeners_hidden;
    public boolean conference;
    public boolean min;

    @Override
    public String getName() {
        return "groupCall";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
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
        if (hasFlag(flags, FLAG_20)) {
            send_paid_messages_stars = stream.readInt64(exception);
        }
        if (hasFlag(flags, FLAG_21)) {
            default_send_as = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, join_muted);
        flags = setFlag(flags, FLAG_2, can_change_join_muted);
        flags = setFlag(flags, FLAG_6, join_date_asc);
        flags = setFlag(flags, FLAG_8, schedule_start_subscribed);
        flags = setFlag(flags, FLAG_9, can_start_video);
        flags = setFlag(flags, FLAG_11, record_video_active);
        flags = setFlag(flags, FLAG_12, rtmp_stream);
        flags = setFlag(flags, FLAG_13, listeners_hidden);
        flags = setFlag(flags, FLAG_14, conference);
        flags = setFlag(flags, FLAG_15, creator);
        flags = setFlag(flags, FLAG_17, messages_enabled);
        flags = setFlag(flags, FLAG_18, can_change_messages_enabled);
        flags = setFlag(flags, FLAG_19, min);
        stream.writeInt32(flags);
        stream.writeInt64(id);
        stream.writeInt64(access_hash);
        stream.writeInt32(participants_count);
        if (hasFlag(flags, FLAG_3)) {
            stream.writeString(title);
        }
        if (hasFlag(flags, FLAG_4)) {
            stream.writeInt32(stream_dc_id);
        }
        if (hasFlag(flags, FLAG_5)) {
            stream.writeInt32(record_start_date);
        }
        if (hasFlag(flags, FLAG_7)) {
            stream.writeInt32(schedule_date);
        }
        if (hasFlag(flags, FLAG_10)) {
            stream.writeInt32(unmuted_video_count);
        }
        stream.writeInt32(unmuted_video_limit);
        stream.writeInt32(version);
        if (hasFlag(flags, FLAG_16)) {
            stream.writeString(invite_link);
        }
        if (hasFlag(flags, FLAG_20)) {
            stream.writeInt64(send_paid_messages_stars);
        }
        if (hasFlag(flags, FLAG_21)) {
            default_send_as.serializeToStream(stream);
        }
    }
}
