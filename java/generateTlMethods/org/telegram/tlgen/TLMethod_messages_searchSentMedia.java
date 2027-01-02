// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_searchSentMedia extends TLMethod<TLGen_messages_Messages> {
    public static final int constructor = 0x107e31a0;

    public String q;
    public TLGen_MessagesFilter filter;
    public int limit;

    @Override
    public String getName() {
        return "messages.searchSentMedia";
    }

    @Override
    public TLGen_messages_Messages deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_Messages.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(q);
        filter.serializeToStream(stream);
        stream.writeInt32(limit);
    }
}
