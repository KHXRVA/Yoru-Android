// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_EmojiKeyword extends TLObject {
    public static TLGen_EmojiKeyword TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("EmojiKeyword", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_EmojiKeyword fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_EmojiKeyword_emojiKeyword.constructor:
                return new TLGen_EmojiKeyword_emojiKeyword();
            case TLGen_EmojiKeyword_emojiKeywordDeleted.constructor:
                return new TLGen_EmojiKeyword_emojiKeywordDeleted();
        }
        return null;
    }
}
