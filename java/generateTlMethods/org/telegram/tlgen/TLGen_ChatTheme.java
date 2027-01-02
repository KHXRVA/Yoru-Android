// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_ChatTheme extends TLObject {
    public static TLGen_ChatTheme TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("ChatTheme", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_ChatTheme fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_ChatTheme_chatTheme.constructor:
                return new TLGen_ChatTheme_chatTheme();
            case TLGen_ChatTheme_chatThemeUniqueGift.constructor:
                return new TLGen_ChatTheme_chatThemeUniqueGift();
        }
        return null;
    }
}
