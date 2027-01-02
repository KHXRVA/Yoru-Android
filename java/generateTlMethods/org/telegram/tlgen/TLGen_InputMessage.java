// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_InputMessage extends TLObject {
    public static TLGen_InputMessage TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("InputMessage", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_InputMessage fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_InputMessage_inputMessageCallbackQuery.constructor:
                return new TLGen_InputMessage_inputMessageCallbackQuery();
            case TLGen_InputMessage_inputMessageID.constructor:
                return new TLGen_InputMessage_inputMessageID();
            case TLGen_InputMessage_inputMessagePinned.constructor:
                return new TLGen_InputMessage_inputMessagePinned();
            case TLGen_InputMessage_inputMessageReplyTo.constructor:
                return new TLGen_InputMessage_inputMessageReplyTo();
        }
        return null;
    }
}
