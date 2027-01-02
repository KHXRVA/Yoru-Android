// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_channels_deleteParticipantHistory extends TLMethod<TLGen_messages_AffectedHistory> {
    public static final int constructor = 0x367544db;

    public TLGen_InputChannel channel;
    public TLGen_InputPeer participant;

    @Override
    public String getName() {
        return "channels.deleteParticipantHistory";
    }

    @Override
    public TLGen_messages_AffectedHistory deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_AffectedHistory.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        channel.serializeToStream(stream);
        participant.serializeToStream(stream);
    }
}
