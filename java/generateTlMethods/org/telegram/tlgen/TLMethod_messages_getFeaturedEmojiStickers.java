// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_getFeaturedEmojiStickers extends TLMethod<TLGen_messages_FeaturedStickers> {
    public static final int constructor = 0xecf6736;

    public long hash;

    @Override
    public String getName() {
        return "messages.getFeaturedEmojiStickers";
    }

    @Override
    public TLGen_messages_FeaturedStickers deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_FeaturedStickers.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(hash);
    }
}
