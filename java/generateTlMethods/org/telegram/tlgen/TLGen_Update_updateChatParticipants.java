// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateChatParticipants extends TLGen_Update {
    public static final int constructor = 0x7761198;

    public TLGen_ChatParticipants participants;

    @Override
    public String getName() {
        return "updateChatParticipants";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        participants = TLGen_ChatParticipants.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        participants.serializeToStream(stream);
    }
}
