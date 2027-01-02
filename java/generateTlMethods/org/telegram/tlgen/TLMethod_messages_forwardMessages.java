// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_messages_forwardMessages extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0x13704a7c;

    public int flags;
    public boolean silent;
    public boolean background;
    public boolean with_my_score;
    public boolean drop_author;
    public boolean drop_media_captions;
    public boolean noforwards;
    public boolean allow_paid_floodskip;
    public boolean from_ephemeral;
    public TLGen_InputPeer from_peer;
    public ArrayList<Integer> id = new ArrayList<>();
    public ArrayList<Long> random_id = new ArrayList<>();
    public TLGen_InputPeer to_peer;
    public int top_msg_id;
    public TLGen_InputReplyTo reply_to;
    public int schedule_date;
    public int schedule_repeat_period;
    public TLGen_InputPeer send_as;
    public TLGen_InputQuickReplyShortcut quick_reply_shortcut;
    public long effect;
    public int video_timestamp;
    public long allow_paid_stars;
    public TLGen_SuggestedPost suggested_post;

    @Override
    public String getName() {
        return "messages.forwardMessages";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_5, silent);
        flags = setFlag(flags, FLAG_6, background);
        flags = setFlag(flags, FLAG_8, with_my_score);
        flags = setFlag(flags, FLAG_11, drop_author);
        flags = setFlag(flags, FLAG_12, drop_media_captions);
        flags = setFlag(flags, FLAG_14, noforwards);
        flags = setFlag(flags, FLAG_19, allow_paid_floodskip);
        flags = setFlag(flags, FLAG_25, from_ephemeral);
        flags = setFlag(flags, FLAG_22, reply_to != null);
        flags = setFlag(flags, FLAG_13, send_as != null);
        flags = setFlag(flags, FLAG_17, quick_reply_shortcut != null);
        flags = setFlag(flags, FLAG_23, suggested_post != null);
        stream.writeInt32(flags);
        from_peer.serializeToStream(stream);
        Vector.serializeInt(stream, id);
        Vector.serializeLong(stream, random_id);
        to_peer.serializeToStream(stream);
        if (hasFlag(flags, FLAG_9)) {
            stream.writeInt32(top_msg_id);
        }
        if (hasFlag(flags, FLAG_22)) {
            reply_to.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_10)) {
            stream.writeInt32(schedule_date);
        }
        if (hasFlag(flags, FLAG_24)) {
            stream.writeInt32(schedule_repeat_period);
        }
        if (hasFlag(flags, FLAG_13)) {
            send_as.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_17)) {
            quick_reply_shortcut.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_18)) {
            stream.writeInt64(effect);
        }
        if (hasFlag(flags, FLAG_20)) {
            stream.writeInt32(video_timestamp);
        }
        if (hasFlag(flags, FLAG_21)) {
            stream.writeInt64(allow_paid_stars);
        }
        if (hasFlag(flags, FLAG_23)) {
            suggested_post.serializeToStream(stream);
        }
    }
}
