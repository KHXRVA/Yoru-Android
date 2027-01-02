// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_aicompose_getToneExample extends TLMethod<TLGen_AiComposeToneExample> {
    public static final int constructor = 0xd1b4ab14;

    public TLGen_InputAiComposeTone tone;
    public int num;

    @Override
    public String getName() {
        return "aicompose.getToneExample";
    }

    @Override
    public TLGen_AiComposeToneExample deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_AiComposeToneExample.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        tone.serializeToStream(stream);
        stream.writeInt32(num);
    }
}
