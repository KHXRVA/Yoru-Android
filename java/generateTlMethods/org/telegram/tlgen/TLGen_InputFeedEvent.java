// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_InputFeedEvent extends TLObject {
    public static final int constructor = 0x6f89170e;

    public TLGen_InputPeer peer;
    public int msg_id;
    public String action;
    public String surface;
    public int flags;
    public long recommendation_id;
    public int recommendation_rank;
    public String recommendation_role;
    public String kind;
    public int duration_ms;
    public int event_time;
    public long random_id;

    public static TLGen_InputFeedEvent TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_InputFeedEvent result = TLGen_InputFeedEvent.constructor != constructor ? null : new TLGen_InputFeedEvent();
        return TLdeserialize("inputFeedEvent", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "inputFeedEvent";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        peer = TLGen_InputPeer.TLdeserialize(stream, stream.readInt32(exception), exception);
        msg_id = stream.readInt32(exception);
        action = stream.readString(exception);
        surface = stream.readString(exception);
        flags = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_0)) {
            recommendation_id = stream.readInt64(exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            recommendation_rank = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            recommendation_role = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_3)) {
            kind = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_4)) {
            duration_ms = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_5)) {
            event_time = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_6)) {
            random_id = stream.readInt64(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        stream.writeInt32(msg_id);
        stream.writeString(action);
        stream.writeString(surface);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt64(recommendation_id);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt32(recommendation_rank);
        }
        if (hasFlag(flags, FLAG_2)) {
            stream.writeString(recommendation_role);
        }
        if (hasFlag(flags, FLAG_3)) {
            stream.writeString(kind);
        }
        if (hasFlag(flags, FLAG_4)) {
            stream.writeInt32(duration_ms);
        }
        if (hasFlag(flags, FLAG_5)) {
            stream.writeInt32(event_time);
        }
        if (hasFlag(flags, FLAG_6)) {
            stream.writeInt64(random_id);
        }
    }
}
