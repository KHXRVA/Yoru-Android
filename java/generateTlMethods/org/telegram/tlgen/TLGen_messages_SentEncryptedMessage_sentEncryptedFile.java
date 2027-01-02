// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_messages_SentEncryptedMessage_sentEncryptedFile extends TLGen_messages_SentEncryptedMessage {
    public static final int constructor = 0x9493ff32;

    @Override
    public String getName() {
        return "messages.sentEncryptedFile";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        date = stream.readInt32(exception);
        file = TLGen_EncryptedFile.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(date);
        file.serializeToStream(stream);
    }
}
