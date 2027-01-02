// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_InputAiComposeTone_inputAiComposeToneSingleUse extends TLGen_InputAiComposeTone {
    public static final int constructor = 0xe0c35af;

    public String custom_prompt;

    @Override
    public String getName() {
        return "inputAiComposeToneSingleUse";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        custom_prompt = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(custom_prompt);
    }
}
