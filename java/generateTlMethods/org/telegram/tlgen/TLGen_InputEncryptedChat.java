// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_InputEncryptedChat extends TLObject {
    public static final int constructor = 0xf141b5e1;

    public int chat_id;
    public long access_hash;

    public static TLGen_InputEncryptedChat TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_InputEncryptedChat result = TLGen_InputEncryptedChat.constructor != constructor ? null : new TLGen_InputEncryptedChat();
        return TLdeserialize("inputEncryptedChat", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "inputEncryptedChat";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        chat_id = stream.readInt32(exception);
        access_hash = stream.readInt64(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(chat_id);
        stream.writeInt64(access_hash);
    }
}
