// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_getPersonalChannelHistory extends TLMethod<TLGen_messages_Messages> {
    public static final int constructor = 0x55fb0996;

    public TLGen_InputUser user_id;
    public int limit;
    public int max_id;
    public int min_id;
    public long hash;

    @Override
    public String getName() {
        return "messages.getPersonalChannelHistory";
    }

    @Override
    public TLGen_messages_Messages deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_Messages.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        user_id.serializeToStream(stream);
        stream.writeInt32(limit);
        stream.writeInt32(max_id);
        stream.writeInt32(min_id);
        stream.writeInt64(hash);
    }
}
