// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_ShareTheme extends TLObject {
    public static TLGen_ShareTheme TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("ShareTheme", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_ShareTheme fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_ShareTheme_inputShareThemeGift.constructor:
                return new TLGen_ShareTheme_inputShareThemeGift();
            case TLGen_ShareTheme_shareThemeDefault.constructor:
                return new TLGen_ShareTheme_shareThemeDefault();
            case TLGen_ShareTheme_shareThemeEmojiBackdrop.constructor:
                return new TLGen_ShareTheme_shareThemeEmojiBackdrop();
            case TLGen_ShareTheme_shareThemeGift.constructor:
                return new TLGen_ShareTheme_shareThemeGift();
        }
        return null;
    }
}
