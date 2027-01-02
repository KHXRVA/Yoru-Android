// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_FeedItem extends TLObject {
    public static TLGen_FeedItem TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("FeedItem", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_FeedItem fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_FeedItem_feedItemInterestCategories.constructor:
                return new TLGen_FeedItem_feedItemInterestCategories();
            case TLGen_FeedItem_feedItemMessage.constructor:
                return new TLGen_FeedItem_feedItemMessage();
            case TLGen_FeedItem_feedItemMessageGroup.constructor:
                return new TLGen_FeedItem_feedItemMessageGroup();
        }
        return null;
    }
}
