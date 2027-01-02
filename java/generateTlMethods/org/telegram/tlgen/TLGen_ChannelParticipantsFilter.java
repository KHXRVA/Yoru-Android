// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_ChannelParticipantsFilter extends TLObject {
    public String q;

    public static TLGen_ChannelParticipantsFilter TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("ChannelParticipantsFilter", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_ChannelParticipantsFilter fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_ChannelParticipantsFilter_channelParticipantsAdmins.constructor:
                return new TLGen_ChannelParticipantsFilter_channelParticipantsAdmins();
            case TLGen_ChannelParticipantsFilter_channelParticipantsBanned.constructor:
                return new TLGen_ChannelParticipantsFilter_channelParticipantsBanned();
            case TLGen_ChannelParticipantsFilter_channelParticipantsBots.constructor:
                return new TLGen_ChannelParticipantsFilter_channelParticipantsBots();
            case TLGen_ChannelParticipantsFilter_channelParticipantsContacts.constructor:
                return new TLGen_ChannelParticipantsFilter_channelParticipantsContacts();
            case TLGen_ChannelParticipantsFilter_channelParticipantsKicked.constructor:
                return new TLGen_ChannelParticipantsFilter_channelParticipantsKicked();
            case TLGen_ChannelParticipantsFilter_channelParticipantsMentions.constructor:
                return new TLGen_ChannelParticipantsFilter_channelParticipantsMentions();
            case TLGen_ChannelParticipantsFilter_channelParticipantsRecent.constructor:
                return new TLGen_ChannelParticipantsFilter_channelParticipantsRecent();
            case TLGen_ChannelParticipantsFilter_channelParticipantsSearch.constructor:
                return new TLGen_ChannelParticipantsFilter_channelParticipantsSearch();
        }
        return null;
    }
}
