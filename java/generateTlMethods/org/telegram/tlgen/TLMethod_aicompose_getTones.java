// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_aicompose_getTones extends TLMethod<TLGen_aicompose_Tones> {
    public static final int constructor = 0xabd59201;

    public long hash;

    @Override
    public String getName() {
        return "aicompose.getTones";
    }

    @Override
    public TLGen_aicompose_Tones deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_aicompose_Tones.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(hash);
    }
}
