// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

public final class TLGen_Updates_updatesCombined extends TLGen_Updates {
    public static final int constructor = 0x725b04c3;

    @Override
    public String getName() {
        return "updatesCombined";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        updates = Vector.deserialize(stream, TLGen_Update::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
        chats = Vector.deserialize(stream, TLGen_Chat::TLdeserialize, exception);
        date = stream.readInt32(exception);
        seq_start = stream.readInt32(exception);
        seq = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, updates);
        Vector.serialize(stream, users);
        Vector.serialize(stream, chats);
        stream.writeInt32(date);
        stream.writeInt32(seq_start);
        stream.writeInt32(seq);
    }
}
