// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateChatParticipantRank extends TLGen_Update {
    public static final int constructor = 0xbd8367b9;

    public long chat_id;
    public long user_id;
    public String rank;
    public int version;

    @Override
    public String getName() {
        return "updateChatParticipantRank";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        chat_id = stream.readInt64(exception);
        user_id = stream.readInt64(exception);
        rank = stream.readString(exception);
        version = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(chat_id);
        stream.writeInt64(user_id);
        stream.writeString(rank);
        stream.writeInt32(version);
    }
}
