// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

public final class TLGen_Update_updateEncryption extends TLGen_Update {
    public static final int constructor = 0xb4a2e88d;

    public TLRPC.EncryptedChat chat;
    public int date;

    @Override
    public String getName() {
        return "updateEncryption";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        chat = TLRPC.EncryptedChat.TLdeserialize(stream, stream.readInt32(exception), exception);
        date = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        chat.serializeToStream(stream);
        stream.writeInt32(date);
    }
}
