// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_getOldFeaturedStickers extends TLMethod<TLGen_messages_FeaturedStickers> {
    public static final int constructor = 0x7ed094a1;

    public int offset;
    public int limit;
    public long hash;

    @Override
    public String getName() {
        return "messages.getOldFeaturedStickers";
    }

    @Override
    public TLGen_messages_FeaturedStickers deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_FeaturedStickers.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(offset);
        stream.writeInt32(limit);
        stream.writeInt64(hash);
    }
}
