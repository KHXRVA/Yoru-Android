// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_sendScreenshotNotification extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0xa1405817;

    public TLGen_InputPeer peer;
    public TLGen_InputReplyTo reply_to;
    public long random_id;

    @Override
    public String getName() {
        return "messages.sendScreenshotNotification";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        reply_to.serializeToStream(stream);
        stream.writeInt64(random_id);
    }
}
