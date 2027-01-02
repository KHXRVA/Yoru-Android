// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_channels_ChannelParticipant extends TLObject {
    public static final int constructor = 0xdfb80317;

    public TLRPC.ChannelParticipant participant;
    public ArrayList<TLGen_Chat> chats = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();

    public static TLGen_channels_ChannelParticipant TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_channels_ChannelParticipant result = TLGen_channels_ChannelParticipant.constructor != constructor ? null : new TLGen_channels_ChannelParticipant();
        return TLdeserialize("channels.channelParticipant", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "channels.channelParticipant";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        participant = TLRPC.ChannelParticipant.TLdeserialize(stream, stream.readInt32(exception), exception);
        chats = Vector.deserialize(stream, TLGen_Chat::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        participant.serializeToStream(stream);
        Vector.serialize(stream, chats);
        Vector.serialize(stream, users);
    }
}
