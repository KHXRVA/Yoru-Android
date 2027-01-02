// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_getDialogFilters extends TLMethod<TLGen_messages_DialogFilters> {
    public static final int constructor = 0xefd48c89;

    @Override
    public String getName() {
        return "messages.getDialogFilters";
    }

    @Override
    public TLGen_messages_DialogFilters deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_DialogFilters.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
