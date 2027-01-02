// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_InputAiComposeTone extends TLObject {
    public static TLGen_InputAiComposeTone TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("InputAiComposeTone", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_InputAiComposeTone fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_InputAiComposeTone_inputAiComposeToneDefault.constructor:
                return new TLGen_InputAiComposeTone_inputAiComposeToneDefault();
            case TLGen_InputAiComposeTone_inputAiComposeToneID.constructor:
                return new TLGen_InputAiComposeTone_inputAiComposeToneID();
            case TLGen_InputAiComposeTone_inputAiComposeToneSingleUse.constructor:
                return new TLGen_InputAiComposeTone_inputAiComposeToneSingleUse();
            case TLGen_InputAiComposeTone_inputAiComposeToneSlug.constructor:
                return new TLGen_InputAiComposeTone_inputAiComposeToneSlug();
        }
        return null;
    }
}
