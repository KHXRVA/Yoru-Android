// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_getAvailableEffects extends TLMethod<TLGen_messages_AvailableEffects> {
    public static final int constructor = 0xdea20a39;

    public int hash;

    @Override
    public String getName() {
        return "messages.getAvailableEffects";
    }

    @Override
    public TLGen_messages_AvailableEffects deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_AvailableEffects.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(hash);
    }
}
