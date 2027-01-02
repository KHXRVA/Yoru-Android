// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_searchEmojiStickerSets extends TLMethod<TLGen_messages_FoundStickerSets> {
    public static final int constructor = 0x92b4494c;

    private int flags;
    public boolean exclude_featured;
    public String q;
    public long hash;

    @Override
    public String getName() {
        return "messages.searchEmojiStickerSets";
    }

    @Override
    public TLGen_messages_FoundStickerSets deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_FoundStickerSets.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, exclude_featured);
        stream.writeInt32(flags);
        stream.writeString(q);
        stream.writeInt64(hash);
    }
}
