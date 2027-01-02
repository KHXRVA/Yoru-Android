// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_feed_InterestCategories extends TLObject {
    public static TLGen_feed_InterestCategories TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("feed.InterestCategories", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_feed_InterestCategories fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_feed_InterestCategories_interestCategories.constructor:
                return new TLGen_feed_InterestCategories_interestCategories();
            case TLGen_feed_InterestCategories_interestCategoriesNotModified.constructor:
                return new TLGen_feed_InterestCategories_interestCategoriesNotModified();
        }
        return null;
    }
}
