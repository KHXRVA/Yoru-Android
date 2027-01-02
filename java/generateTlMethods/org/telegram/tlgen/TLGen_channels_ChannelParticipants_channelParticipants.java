// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

public final class TLGen_channels_ChannelParticipants_channelParticipants extends TLGen_channels_ChannelParticipants {
    public static final int constructor = 0x9ab0feaf;

    @Override
    public String getName() {
        return "channels.channelParticipants";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        count = stream.readInt32(exception);
        participants = Vector.deserialize(stream, TLRPC.ChannelParticipant::TLdeserialize, exception);
        chats = Vector.deserialize(stream, TLGen_Chat::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(count);
        Vector.serialize(stream, participants);
        Vector.serialize(stream, chats);
        Vector.serialize(stream, users);
    }
}
