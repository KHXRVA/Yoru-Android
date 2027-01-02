// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_feed_InterestCategories_interestCategoriesNotModified extends TLGen_feed_InterestCategories {
    public static final int constructor = 0x79cf2195;

    @Override
    public String getName() {
        return "feed.interestCategoriesNotModified";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
