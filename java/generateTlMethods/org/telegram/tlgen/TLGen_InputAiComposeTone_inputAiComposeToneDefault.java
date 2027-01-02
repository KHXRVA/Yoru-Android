// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputAiComposeTone_inputAiComposeToneDefault extends TLGen_InputAiComposeTone {
    public static final int constructor = 0x1fe9a9bf;

    public String tone;

    @Override
    public String getName() {
        return "inputAiComposeToneDefault";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        tone = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(tone);
    }
}
