// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_messages_EmojiGameInfo_emojiGameUnavailable extends TLGen_messages_EmojiGameInfo {
    public static final int constructor = 0x59e65335;

    @Override
    public String getName() {
        return "messages.emojiGameUnavailable";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
