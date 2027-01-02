// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_getDhConfig extends TLMethod<TLGen_messages_DhConfig> {
    public static final int constructor = 0x26cf8950;

    public int version;
    public int random_length;

    @Override
    public String getName() {
        return "messages.getDhConfig";
    }

    @Override
    public TLGen_messages_DhConfig deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_DhConfig.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(version);
        stream.writeInt32(random_length);
    }
}
