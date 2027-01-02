// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_getEmojiGameInfo extends TLMethod<TLGen_messages_EmojiGameInfo> {
    public static final int constructor = 0xfb7e8ca7;

    @Override
    public String getName() {
        return "messages.getEmojiGameInfo";
    }

    @Override
    public TLGen_messages_EmojiGameInfo deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_EmojiGameInfo.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
