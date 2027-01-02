// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_messages_EmojiGameInfo extends TLObject {
    public static TLGen_messages_EmojiGameInfo TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("messages.EmojiGameInfo", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_messages_EmojiGameInfo fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_messages_EmojiGameInfo_emojiGameDiceInfo.constructor:
                return new TLGen_messages_EmojiGameInfo_emojiGameDiceInfo();
            case TLGen_messages_EmojiGameInfo_emojiGameUnavailable.constructor:
                return new TLGen_messages_EmojiGameInfo_emojiGameUnavailable();
        }
        return null;
    }
}
