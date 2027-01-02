// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_account_getChannelDefaultEmojiStatuses extends TLMethod<TLGen_account_EmojiStatuses> {
    public static final int constructor = 0x7727a7d5;

    public long hash;

    @Override
    public String getName() {
        return "account.getChannelDefaultEmojiStatuses";
    }

    @Override
    public TLGen_account_EmojiStatuses deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_account_EmojiStatuses.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(hash);
    }
}
