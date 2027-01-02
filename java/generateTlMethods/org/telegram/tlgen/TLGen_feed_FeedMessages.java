// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_feed_FeedMessages extends TLObject {
    public static TLGen_feed_FeedMessages TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("feed.FeedMessages", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_feed_FeedMessages fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_feed_FeedMessages_feedMessages.constructor:
                return new TLGen_feed_FeedMessages_feedMessages();
            case TLGen_feed_FeedMessages_feedMessagesNotModified.constructor:
                return new TLGen_feed_FeedMessages_feedMessagesNotModified();
        }
        return null;
    }
}
