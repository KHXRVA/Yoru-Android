// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateChatParticipantAdd extends TLGen_Update {
    public static final int constructor = 0x3dda5451;

    public long chat_id;
    public long user_id;
    public long inviter_id;
    public int date;
    public int version;

    @Override
    public String getName() {
        return "updateChatParticipantAdd";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        chat_id = stream.readInt64(exception);
        user_id = stream.readInt64(exception);
        inviter_id = stream.readInt64(exception);
        date = stream.readInt32(exception);
        version = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(chat_id);
        stream.writeInt64(user_id);
        stream.writeInt64(inviter_id);
        stream.writeInt32(date);
        stream.writeInt32(version);
    }
}
