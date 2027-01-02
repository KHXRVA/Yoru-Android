// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

import java.util.ArrayList;

public abstract class TLGen_EmojiGroup extends TLObject {
    public String title;
    public long icon_emoji_id;
    public ArrayList<String> emoticons = new ArrayList<>();

    public static TLGen_EmojiGroup TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("EmojiGroup", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_EmojiGroup fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_EmojiGroup_emojiGroup.constructor:
                return new TLGen_EmojiGroup_emojiGroup();
            case TLGen_EmojiGroup_emojiGroupGreeting.constructor:
                return new TLGen_EmojiGroup_emojiGroupGreeting();
            case TLGen_EmojiGroup_emojiGroupPremium.constructor:
                return new TLGen_EmojiGroup_emojiGroupPremium();
        }
        return null;
    }
}
