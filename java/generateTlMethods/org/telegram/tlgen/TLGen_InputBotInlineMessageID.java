// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_InputBotInlineMessageID extends TLObject {
    public static TLGen_InputBotInlineMessageID TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("InputBotInlineMessageID", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_InputBotInlineMessageID fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_InputBotInlineMessageID_inputBotInlineMessageID.constructor:
                return new TLGen_InputBotInlineMessageID_inputBotInlineMessageID();
        }
        return null;
    }
}
