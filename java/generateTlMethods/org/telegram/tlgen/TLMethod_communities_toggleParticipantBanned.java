// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_communities_toggleParticipantBanned extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0x9967ad0f;

    private int flags;
    public boolean unban;
    public TLGen_InputChannel community;
    public TLGen_InputPeer participant;

    @Override
    public String getName() {
        return "communities.toggleParticipantBanned";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, unban);
        stream.writeInt32(flags);
        community.serializeToStream(stream);
        participant.serializeToStream(stream);
    }
}
