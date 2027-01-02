// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_getEmojiStickerGroups extends TLMethod<TLGen_messages_EmojiGroups> {
    public static final int constructor = 0x1dd840f5;

    public int hash;

    @Override
    public String getName() {
        return "messages.getEmojiStickerGroups";
    }

    @Override
    public TLGen_messages_EmojiGroups deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_EmojiGroups.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(hash);
    }
}
