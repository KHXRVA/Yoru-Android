// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_getDefaultHistoryTTL extends TLMethod<TLGen_DefaultHistoryTTL> {
    public static final int constructor = 0x658b7188;

    @Override
    public String getName() {
        return "messages.getDefaultHistoryTTL";
    }

    @Override
    public TLGen_DefaultHistoryTTL deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_DefaultHistoryTTL.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
