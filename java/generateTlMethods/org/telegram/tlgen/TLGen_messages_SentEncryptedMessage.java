// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_messages_SentEncryptedMessage extends TLObject {
    public int date;
    public TLGen_EncryptedFile file;

    public static TLGen_messages_SentEncryptedMessage TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("messages.SentEncryptedMessage", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_messages_SentEncryptedMessage fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_messages_SentEncryptedMessage_sentEncryptedFile.constructor:
                return new TLGen_messages_SentEncryptedMessage_sentEncryptedFile();
            case TLGen_messages_SentEncryptedMessage_sentEncryptedMessage.constructor:
                return new TLGen_messages_SentEncryptedMessage_sentEncryptedMessage();
        }
        return null;
    }
}
