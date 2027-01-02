// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_sendEncrypted extends TLMethod<TLGen_messages_SentEncryptedMessage> {
    public static final int constructor = 0x44fa7a15;

    private int flags;
    public boolean silent;
    public TLGen_InputEncryptedChat peer;
    public long random_id;
    public NativeByteBuffer data;

    @Override
    public String getName() {
        return "messages.sendEncrypted";
    }

    @Override
    public TLGen_messages_SentEncryptedMessage deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_SentEncryptedMessage.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, silent);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        stream.writeInt64(random_id);
        stream.writeByteBuffer(data);
    }

    @Override
    public void freeResources() {
        if (disableFree) {
            return;
        }
        if (data != null) {
            data.reuse();
            data = null;
        }
    }
}
