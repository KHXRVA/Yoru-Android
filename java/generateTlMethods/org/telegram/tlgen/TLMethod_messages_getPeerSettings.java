// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_getPeerSettings extends TLMethod<TLGen_messages_PeerSettings> {
    public static final int constructor = 0xefd9a6a2;

    public TLGen_InputPeer peer;

    @Override
    public String getName() {
        return "messages.getPeerSettings";
    }

    @Override
    public TLGen_messages_PeerSettings deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_PeerSettings.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
    }
}
