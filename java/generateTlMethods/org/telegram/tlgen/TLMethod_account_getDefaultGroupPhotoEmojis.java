// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_account_getDefaultGroupPhotoEmojis extends TLMethod<TLGen_EmojiList> {
    public static final int constructor = 0x915860ae;

    public long hash;

    @Override
    public String getName() {
        return "account.getDefaultGroupPhotoEmojis";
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
