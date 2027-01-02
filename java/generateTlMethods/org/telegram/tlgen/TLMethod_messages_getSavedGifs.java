// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_getSavedGifs extends TLMethod<TLGen_messages_SavedGifs> {
    public static final int constructor = 0x5cf09635;

    public long hash;

    @Override
    public String getName() {
        return "messages.getSavedGifs";
    }

    @Override
    public TLGen_messages_SavedGifs deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_SavedGifs.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(hash);
    }
}
