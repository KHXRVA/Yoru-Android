// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

public final class TLMethod_messages_getDocumentByHash extends TLMethod<TLRPC.Document> {
    public static final int constructor = 0xb1f2061f;

    public byte[] sha256;
    public long size;
    public String mime_type;

    @Override
    public String getName() {
        return "messages.getDocumentByHash";
    }

    @Override
    public TLRPC.Document deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLRPC.Document.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeByteArray(sha256);
        stream.writeInt64(size);
        stream.writeString(mime_type);
    }
}
