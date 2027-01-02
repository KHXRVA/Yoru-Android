// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_deletePhoneCallHistory extends TLMethod<TLGen_messages_AffectedFoundMessages> {
    public static final int constructor = 0xf9cbe409;

    private int flags;
    public boolean revoke;

    @Override
    public String getName() {
        return "messages.deletePhoneCallHistory";
    }

    @Override
    public TLGen_messages_AffectedFoundMessages deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_AffectedFoundMessages.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, revoke);
        stream.writeInt32(flags);
    }
}
