// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_aicompose_getTone extends TLMethod<TLGen_aicompose_Tones> {
    public static final int constructor = 0xb2e8ba03;

    public TLGen_InputAiComposeTone tone;

    @Override
    public String getName() {
        return "aicompose.getTone";
    }

    @Override
    public TLGen_aicompose_Tones deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_aicompose_Tones.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        tone.serializeToStream(stream);
    }
}
