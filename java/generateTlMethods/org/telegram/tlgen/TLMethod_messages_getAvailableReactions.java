// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_getAvailableReactions extends TLMethod<TLGen_messages_AvailableReactions> {
    public static final int constructor = 0x18dea0ac;

    public int hash;

    @Override
    public String getName() {
        return "messages.getAvailableReactions";
    }

    @Override
    public TLGen_messages_AvailableReactions deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_AvailableReactions.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(hash);
    }
}
