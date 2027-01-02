// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_communities_getParticipantJoinedChats extends TLMethod<TLGen_communities_ParticipantJoinedChats> {
    public static final int constructor = 0xf87eabab;

    public TLGen_InputChannel community;
    public TLGen_InputPeer participant;

    @Override
    public String getName() {
        return "communities.getParticipantJoinedChats";
    }

    @Override
    public TLGen_communities_ParticipantJoinedChats deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_communities_ParticipantJoinedChats.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        community.serializeToStream(stream);
        participant.serializeToStream(stream);
    }
}
