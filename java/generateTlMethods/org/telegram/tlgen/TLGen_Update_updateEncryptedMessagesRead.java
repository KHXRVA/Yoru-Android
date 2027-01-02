// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateEncryptedMessagesRead extends TLGen_Update {
    public static final int constructor = 0x38fe25b7;

    public int chat_id;
    public int max_date;
    public int date;

    @Override
    public String getName() {
        return "updateEncryptedMessagesRead";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        chat_id = stream.readInt32(exception);
        max_date = stream.readInt32(exception);
        date = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(chat_id);
        stream.writeInt32(max_date);
        stream.writeInt32(date);
    }
}
