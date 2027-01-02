// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_getRecentReactions extends TLMethod<TLGen_messages_Reactions> {
    public static final int constructor = 0x39461db2;

    public int limit;
    public long hash;

    @Override
    public String getName() {
        return "messages.getRecentReactions";
    }

    @Override
    public TLGen_messages_Reactions deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_Reactions.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(limit);
        stream.writeInt64(hash);
    }
}
