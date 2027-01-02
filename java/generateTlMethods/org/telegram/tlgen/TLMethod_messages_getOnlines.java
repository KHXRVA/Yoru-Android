// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_getOnlines extends TLMethod<TLGen_ChatOnlines> {
    public static final int constructor = 0x6e2be050;

    public TLGen_InputPeer peer;

    @Override
    public String getName() {
        return "messages.getOnlines";
    }

    @Override
    public TLGen_ChatOnlines deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_ChatOnlines.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
    }
}
