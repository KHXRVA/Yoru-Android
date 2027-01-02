// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_messages_EmojiGroups_emojiGroupsNotModified extends TLGen_messages_EmojiGroups {
    public static final int constructor = 0x6fb4ad87;

    @Override
    public String getName() {
        return "messages.emojiGroupsNotModified";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
