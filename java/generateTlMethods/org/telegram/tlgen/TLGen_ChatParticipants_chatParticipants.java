// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

public class TLGen_ChatParticipants_chatParticipants extends TLGen_ChatParticipants {
    public static final int constructor = 0x3cbc93f8;

    @Override
    public String getName() {
        return "chatParticipants";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        chat_id = stream.readInt64(exception);
        participants = Vector.deserialize(stream, TLRPC.ChatParticipant::TLdeserialize, exception);
        version = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(chat_id);
        Vector.serialize(stream, participants);
        stream.writeInt32(version);
    }
}
