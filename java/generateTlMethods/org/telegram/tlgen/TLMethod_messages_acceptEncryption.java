// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

public final class TLMethod_messages_acceptEncryption extends TLMethod<TLRPC.EncryptedChat> {
    public static final int constructor = 0x3dbc0415;

    public TLGen_InputEncryptedChat peer;
    public byte[] g_b;
    public long key_fingerprint;

    @Override
    public String getName() {
        return "messages.acceptEncryption";
    }

    @Override
    public TLRPC.EncryptedChat deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLRPC.EncryptedChat.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        stream.writeByteArray(g_b);
        stream.writeInt64(key_fingerprint);
    }
}
