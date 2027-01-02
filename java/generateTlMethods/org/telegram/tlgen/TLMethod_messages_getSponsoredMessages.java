// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_getSponsoredMessages extends TLMethod<TLGen_messages_SponsoredMessages> {
    public static final int constructor = 0x3d6ce850;

    public int flags;
    public TLGen_InputPeer peer;
    public int msg_id;

    @Override
    public String getName() {
        return "messages.getSponsoredMessages";
    }

    @Override
    public TLGen_messages_SponsoredMessages deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_SponsoredMessages.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt32(msg_id);
        }
    }
}
