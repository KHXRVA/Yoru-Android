// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_account_EmojiStatuses_emojiStatusesNotModified extends TLGen_account_EmojiStatuses {
    public static final int constructor = 0xd08ce645;

    @Override
    public String getName() {
        return "account.emojiStatusesNotModified";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
