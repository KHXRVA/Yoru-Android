// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_EmojiList_emojiListNotModified extends TLGen_EmojiList {
    public static final int constructor = 0x481eadfa;

    @Override
    public String getName() {
        return "emojiListNotModified";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
