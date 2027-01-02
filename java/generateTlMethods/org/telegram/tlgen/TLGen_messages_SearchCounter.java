// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_messages_SearchCounter extends TLObject {
    public static final int constructor = 0xe844ebff;

    private int flags;
    public boolean inexact;
    public TLGen_MessagesFilter filter;
    public int count;

    public static TLGen_messages_SearchCounter TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_messages_SearchCounter result = TLGen_messages_SearchCounter.constructor != constructor ? null : new TLGen_messages_SearchCounter();
        return TLdeserialize("messages.searchCounter", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "messages.searchCounter";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        inexact = hasFlag(flags, FLAG_1);
        filter = TLGen_MessagesFilter.TLdeserialize(stream, stream.readInt32(exception), exception);
        count = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, inexact);
        stream.writeInt32(flags);
        filter.serializeToStream(stream);
        stream.writeInt32(count);
    }
}
