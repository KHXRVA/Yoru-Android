// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_EmojiList extends TLObject {
    public static TLGen_EmojiList TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("EmojiList", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_EmojiList fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_EmojiList_emojiList.constructor:
                return new TLGen_EmojiList_emojiList();
            case TLGen_EmojiList_emojiListNotModified.constructor:
                return new TLGen_EmojiList_emojiListNotModified();
        }
        return null;
    }
}
