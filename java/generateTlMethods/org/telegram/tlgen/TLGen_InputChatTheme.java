// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_InputChatTheme extends TLObject {
    public static TLGen_InputChatTheme TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("InputChatTheme", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_InputChatTheme fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_InputChatTheme_inputChatTheme.constructor:
                return new TLGen_InputChatTheme_inputChatTheme();
            case TLGen_InputChatTheme_inputChatThemeEmpty.constructor:
                return new TLGen_InputChatTheme_inputChatThemeEmpty();
            case TLGen_InputChatTheme_inputChatThemeUniqueGift.constructor:
                return new TLGen_InputChatTheme_inputChatThemeUniqueGift();
        }
        return null;
    }
}
