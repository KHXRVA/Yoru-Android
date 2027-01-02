// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_account_getChannelRestrictedStatusEmojis extends TLMethod<TLGen_EmojiList> {
    public static final int constructor = 0x35a9e0d5;

    public long hash;

    @Override
    public String getName() {
        return "account.getChannelRestrictedStatusEmojis";
    }

    @Override
    public TLGen_EmojiList deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_EmojiList.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(hash);
    }
}
