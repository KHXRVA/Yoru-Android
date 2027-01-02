// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_EncryptedMessage extends TLObject {
    public int chat_id;
    public int date;
    public byte[] bytes;
    public TLGen_EncryptedFile file;

    public static TLGen_EncryptedMessage TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("EncryptedMessage", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_EncryptedMessage fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_EncryptedMessage_encryptedMessage.constructor:
                return new TLGen_EncryptedMessage_encryptedMessage();
            case TLGen_EncryptedMessage_encryptedMessageService.constructor:
                return new TLGen_EncryptedMessage_encryptedMessageService();
        }
        return null;
    }
}
