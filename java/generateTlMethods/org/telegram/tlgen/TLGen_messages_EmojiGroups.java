// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_messages_EmojiGroups extends TLObject {
    public static TLGen_messages_EmojiGroups TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("messages.EmojiGroups", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_messages_EmojiGroups fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_messages_EmojiGroups_emojiGroups.constructor:
                return new TLGen_messages_EmojiGroups_emojiGroups();
            case TLGen_messages_EmojiGroups_emojiGroupsNotModified.constructor:
                return new TLGen_messages_EmojiGroups_emojiGroupsNotModified();
        }
        return null;
    }
}
