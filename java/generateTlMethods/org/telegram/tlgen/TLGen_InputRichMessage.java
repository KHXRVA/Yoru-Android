// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_InputRichMessage extends TLObject {
    public static TLGen_InputRichMessage TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("InputRichMessage", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_InputRichMessage fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_InputRichMessage_inputRichMessage.constructor:
                return new TLGen_InputRichMessage_inputRichMessage();
        }
        return null;
    }
}
