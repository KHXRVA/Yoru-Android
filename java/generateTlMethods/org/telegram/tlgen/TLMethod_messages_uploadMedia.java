// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

public final class TLMethod_messages_uploadMedia extends TLMethod<TLRPC.MessageMedia> {
    public static final int constructor = 0x14967978;

    private int flags;
    public String business_connection_id;
    public TLGen_InputPeer peer;
    public TLRPC.InputMedia media;

    @Override
    public String getName() {
        return "messages.uploadMedia";
    }

    @Override
    public TLRPC.MessageMedia deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLRPC.MessageMedia.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, business_connection_id != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(business_connection_id);
        }
        peer.serializeToStream(stream);
        media.serializeToStream(stream);
    }
}
