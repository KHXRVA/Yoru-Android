// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_feed_getInterestCategories extends TLMethod<TLGen_feed_InterestCategories> {
    public static final int constructor = 0xba7a1dba;

    public long hash;

    @Override
    public String getName() {
        return "feed.getInterestCategories";
    }

    @Override
    public TLGen_feed_InterestCategories deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_feed_InterestCategories.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(hash);
    }
}
