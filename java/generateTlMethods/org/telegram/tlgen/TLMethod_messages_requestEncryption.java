// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

public final class TLMethod_messages_requestEncryption extends TLMethod<TLRPC.EncryptedChat> {
    public static final int constructor = 0xf64daf43;

    public TLGen_InputUser user_id;
    public int random_id;
    public byte[] g_a;

    @Override
    public String getName() {
        return "messages.requestEncryption";
    }

    @Override
    public TLRPC.EncryptedChat deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLRPC.EncryptedChat.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        user_id.serializeToStream(stream);
        stream.writeInt32(random_id);
        stream.writeByteArray(g_a);
    }
}
