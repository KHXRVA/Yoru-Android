// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

public final class TLGen_Update_updateChannelParticipant extends TLGen_Update {
    public static final int constructor = 0x985d3abb;

    private int flags;
    public boolean via_chatlist;
    public long channel_id;
    public int date;
    public long actor_id;
    public long user_id;
    public TLRPC.ChannelParticipant prev_participant;
    public TLRPC.ChannelParticipant new_participant;
    public TLGen_ExportedChatInvite invite;
    public int qts;

    @Override
    public String getName() {
        return "updateChannelParticipant";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        via_chatlist = hasFlag(flags, FLAG_3);
        channel_id = stream.readInt64(exception);
        date = stream.readInt32(exception);
        actor_id = stream.readInt64(exception);
        user_id = stream.readInt64(exception);
        if (hasFlag(flags, FLAG_0)) {
            prev_participant = TLRPC.ChannelParticipant.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            new_participant = TLRPC.ChannelParticipant.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            invite = TLGen_ExportedChatInvite.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        qts = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_3, via_chatlist);
        flags = setFlag(flags, FLAG_0, prev_participant != null);
        flags = setFlag(flags, FLAG_1, new_participant != null);
        flags = setFlag(flags, FLAG_2, invite != null);
        stream.writeInt32(flags);
        stream.writeInt64(channel_id);
        stream.writeInt32(date);
        stream.writeInt64(actor_id);
        stream.writeInt64(user_id);
        if (hasFlag(flags, FLAG_0)) {
            prev_participant.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_1)) {
            new_participant.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_2)) {
            invite.serializeToStream(stream);
        }
        stream.writeInt32(qts);
    }
}
