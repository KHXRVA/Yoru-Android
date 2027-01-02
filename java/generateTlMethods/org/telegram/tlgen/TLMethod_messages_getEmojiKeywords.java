// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_getEmojiKeywords extends TLMethod<TLGen_EmojiKeywordsDifference> {
    public static final int constructor = 0x35a0e062;

    public String lang_code;

    @Override
    public String getName() {
        return "messages.getEmojiKeywords";
    }

    @Override
    public TLGen_EmojiKeywordsDifference deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_EmojiKeywordsDifference.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(lang_code);
    }
}
