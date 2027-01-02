// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

public abstract class TLGen_GroupCall extends TLObject {
    public int flags;
    public boolean join_muted;
    public boolean can_change_join_muted;
    public boolean join_date_asc;
    public boolean schedule_start_subscribed;
    public boolean can_start_video;
    public boolean record_video_active;
    public boolean rtmp_stream;
    public boolean creator;
    public long id;
    public long access_hash;
    public int participants_count;
    public String title;
    public int stream_dc_id;
    public int record_start_date;
    public int schedule_date;
    public int unmuted_video_count;
    public int unmuted_video_limit;
    public int version;
    public String invite_link;
    public boolean messages_enabled;
    public boolean can_change_messages_enabled;
    public long send_paid_messages_stars;
    public TLGen_Peer default_send_as;

    public static TLGen_GroupCall TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("GroupCall", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_GroupCall fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_GroupCall_groupCall.constructor:
                return new TLGen_GroupCall_groupCall();
            case TLGen_GroupCall_groupCall_layer216.constructor:
                return new TLGen_GroupCall_groupCall_layer216();
            case TLRPC.TL_groupCall_layer201.constructor:
                return new TLRPC.TL_groupCall_layer201();
            case TLRPC.TL_groupCall_layer201_2.constructor:
                return new TLRPC.TL_groupCall_layer201_2();
            case TLGen_GroupCall_groupCallDiscarded.constructor:
                return new TLGen_GroupCall_groupCallDiscarded();
        }
        return null;
    }
}
