// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateEncryptedChatTyping extends TLGen_Update {
    public static final int constructor = 0x1710f156;

    public int chat_id;

    @Override
    public String getName() {
        return "updateEncryptedChatTyping";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        chat_id = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(chat_id);
    }
}
