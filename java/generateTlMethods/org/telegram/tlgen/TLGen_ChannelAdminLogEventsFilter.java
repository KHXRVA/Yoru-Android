// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_ChannelAdminLogEventsFilter extends TLObject {
    public static final int constructor = 0xea107ae4;

    private int flags;
    public boolean join;
    public boolean leave;
    public boolean invite;
    public boolean ban;
    public boolean unban;
    public boolean kick;
    public boolean unkick;
    public boolean promote;
    public boolean demote;
    public boolean info;
    public boolean settings;
    public boolean pinned;
    public boolean edit;
    public boolean delete;
    public boolean group_call;
    public boolean invites;
    public boolean send;
    public boolean forums;
    public boolean sub_extend;
    public boolean edit_rank;

    public static TLGen_ChannelAdminLogEventsFilter TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_ChannelAdminLogEventsFilter result = TLGen_ChannelAdminLogEventsFilter.constructor != constructor ? null : new TLGen_ChannelAdminLogEventsFilter();
        return TLdeserialize("channelAdminLogEventsFilter", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "channelAdminLogEventsFilter";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        join = hasFlag(flags, FLAG_0);
        leave = hasFlag(flags, FLAG_1);
        invite = hasFlag(flags, FLAG_2);
        ban = hasFlag(flags, FLAG_3);
        unban = hasFlag(flags, FLAG_4);
        kick = hasFlag(flags, FLAG_5);
        unkick = hasFlag(flags, FLAG_6);
        promote = hasFlag(flags, FLAG_7);
        demote = hasFlag(flags, FLAG_8);
        info = hasFlag(flags, FLAG_9);
        settings = hasFlag(flags, FLAG_10);
        pinned = hasFlag(flags, FLAG_11);
        edit = hasFlag(flags, FLAG_12);
        delete = hasFlag(flags, FLAG_13);
        group_call = hasFlag(flags, FLAG_14);
        invites = hasFlag(flags, FLAG_15);
        send = hasFlag(flags, FLAG_16);
        forums = hasFlag(flags, FLAG_17);
        sub_extend = hasFlag(flags, FLAG_18);
        edit_rank = hasFlag(flags, FLAG_19);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, join);
        flags = setFlag(flags, FLAG_1, leave);
        flags = setFlag(flags, FLAG_2, invite);
        flags = setFlag(flags, FLAG_3, ban);
        flags = setFlag(flags, FLAG_4, unban);
        flags = setFlag(flags, FLAG_5, kick);
        flags = setFlag(flags, FLAG_6, unkick);
        flags = setFlag(flags, FLAG_7, promote);
        flags = setFlag(flags, FLAG_8, demote);
        flags = setFlag(flags, FLAG_9, info);
        flags = setFlag(flags, FLAG_10, settings);
        flags = setFlag(flags, FLAG_11, pinned);
        flags = setFlag(flags, FLAG_12, edit);
        flags = setFlag(flags, FLAG_13, delete);
        flags = setFlag(flags, FLAG_14, group_call);
        flags = setFlag(flags, FLAG_15, invites);
        flags = setFlag(flags, FLAG_16, send);
        flags = setFlag(flags, FLAG_17, forums);
        flags = setFlag(flags, FLAG_18, sub_extend);
        flags = setFlag(flags, FLAG_19, edit_rank);
        stream.writeInt32(flags);
    }
}
