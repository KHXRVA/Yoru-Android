// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

public class TLGen_ChatParticipants_chatParticipantsForbidden extends TLGen_ChatParticipants {
    public static final int constructor = 0x8763d3e1;

    public int flags;

    @Override
    public String getName() {
        return "chatParticipantsForbidden";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        chat_id = stream.readInt64(exception);
        if (hasFlag(flags, FLAG_0)) {
            self_participant = TLRPC.ChatParticipant.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        stream.writeInt64(chat_id);
        if (hasFlag(flags, FLAG_0)) {
            self_participant.serializeToStream(stream);
        }
    }
}
