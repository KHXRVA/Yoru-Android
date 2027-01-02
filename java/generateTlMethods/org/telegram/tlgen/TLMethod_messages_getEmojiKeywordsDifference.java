// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_getEmojiKeywordsDifference extends TLMethod<TLGen_EmojiKeywordsDifference> {
    public static final int constructor = 0x1508b6af;

    public String lang_code;
    public int from_version;

    @Override
    public String getName() {
        return "messages.getEmojiKeywordsDifference";
    }

    @Override
    public TLGen_EmojiKeywordsDifference deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_EmojiKeywordsDifference.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(lang_code);
        stream.writeInt32(from_version);
    }
}
