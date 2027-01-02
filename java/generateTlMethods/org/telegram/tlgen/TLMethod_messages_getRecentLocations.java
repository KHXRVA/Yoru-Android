// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_getRecentLocations extends TLMethod<TLGen_messages_Messages> {
    public static final int constructor = 0x702a40e0;

    public TLGen_InputPeer peer;
    public int limit;
    public long hash;

    @Override
    public String getName() {
        return "messages.getRecentLocations";
    }

    @Override
    public TLGen_messages_Messages deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_Messages.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        stream.writeInt32(limit);
        stream.writeInt64(hash);
    }
}
