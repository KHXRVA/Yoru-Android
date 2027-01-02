// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_getFullChat extends TLMethod<TLGen_messages_ChatFull> {
    public static final int constructor = 0xaeb00b34;

    public long chat_id;

    @Override
    public String getName() {
        return "messages.getFullChat";
    }

    @Override
    public TLGen_messages_ChatFull deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_ChatFull.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(chat_id);
    }
}
