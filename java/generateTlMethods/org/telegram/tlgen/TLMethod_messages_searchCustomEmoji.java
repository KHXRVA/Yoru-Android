// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_searchCustomEmoji extends TLMethod<TLGen_EmojiList> {
    public static final int constructor = 0x2c11c0d7;

    public String emoticon;
    public long hash;

    @Override
    public String getName() {
        return "messages.searchCustomEmoji";
    }

    @Override
    public TLGen_EmojiList deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_EmojiList.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(emoticon);
        stream.writeInt64(hash);
    }
}
