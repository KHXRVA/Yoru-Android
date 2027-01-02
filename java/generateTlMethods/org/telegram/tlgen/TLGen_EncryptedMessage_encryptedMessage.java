// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_EncryptedMessage_encryptedMessage extends TLGen_EncryptedMessage {
    public static final int constructor = 0xed18c118;

    public long random_id;

    @Override
    public String getName() {
        return "encryptedMessage";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        random_id = stream.readInt64(exception);
        chat_id = stream.readInt32(exception);
        date = stream.readInt32(exception);
        bytes = stream.readByteArray(exception);
        file = TLGen_EncryptedFile.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(random_id);
        stream.writeInt32(chat_id);
        stream.writeInt32(date);
        stream.writeByteArray(bytes);
        file.serializeToStream(stream);
    }
}
