// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_getPinnedDialogs extends TLMethod<TLGen_messages_PeerDialogs> {
    public static final int constructor = 0xd6b94df2;

    public int folder_id;

    @Override
    public String getName() {
        return "messages.getPinnedDialogs";
    }

    @Override
    public TLGen_messages_PeerDialogs deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_PeerDialogs.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(folder_id);
    }
}
