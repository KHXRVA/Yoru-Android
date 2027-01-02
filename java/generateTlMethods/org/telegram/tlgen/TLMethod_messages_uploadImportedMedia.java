// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

public final class TLMethod_messages_uploadImportedMedia extends TLMethod<TLRPC.MessageMedia> {
    public static final int constructor = 0x2a862092;

    public TLGen_InputPeer peer;
    public long import_id;
    public String file_name;
    public TLRPC.InputMedia media;

    @Override
    public String getName() {
        return "messages.uploadImportedMedia";
    }

    @Override
    public TLRPC.MessageMedia deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLRPC.MessageMedia.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        stream.writeInt64(import_id);
        stream.writeString(file_name);
        media.serializeToStream(stream);
    }
}
