// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

import java.util.ArrayList;

public abstract class TLGen_channels_ChannelParticipants extends TLObject {
    public int count;
    public ArrayList<TLRPC.ChannelParticipant> participants = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();
    public ArrayList<TLGen_Chat> chats = new ArrayList<>();

    public static TLGen_channels_ChannelParticipants TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("channels.ChannelParticipants", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_channels_ChannelParticipants fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_channels_ChannelParticipants_channelParticipants.constructor:
                return new TLGen_channels_ChannelParticipants_channelParticipants();
            case TLGen_channels_ChannelParticipants_channelParticipantsNotModified.constructor:
                return new TLGen_channels_ChannelParticipants_channelParticipantsNotModified();
        }
        return null;
    }
}
