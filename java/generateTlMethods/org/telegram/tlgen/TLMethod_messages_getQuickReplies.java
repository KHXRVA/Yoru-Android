// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_getQuickReplies extends TLMethod<TLGen_messages_QuickReplies> {
    public static final int constructor = 0xd483f2a8;

    public long hash;

    @Override
    public String getName() {
        return "messages.getQuickReplies";
    }

    @Override
    public TLGen_messages_QuickReplies deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_QuickReplies.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(hash);
    }
}
