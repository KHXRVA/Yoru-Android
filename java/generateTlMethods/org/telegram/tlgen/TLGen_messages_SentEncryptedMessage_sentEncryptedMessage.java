// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_messages_SentEncryptedMessage_sentEncryptedMessage extends TLGen_messages_SentEncryptedMessage {
    public static final int constructor = 0x560f8935;

    @Override
    public String getName() {
        return "messages.sentEncryptedMessage";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        date = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(date);
    }
}
