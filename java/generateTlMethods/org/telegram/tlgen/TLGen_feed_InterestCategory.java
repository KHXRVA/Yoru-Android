// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_feed_InterestCategory extends TLObject {
    public static final int constructor = 0x6c4666e3;

    private int flags;
    public int id;
    public String title;
    public String emoji;
    public long emoji_document_id;

    public static TLGen_feed_InterestCategory TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_feed_InterestCategory result = TLGen_feed_InterestCategory.constructor != constructor ? null : new TLGen_feed_InterestCategory();
        return TLdeserialize("feed.interestCategory", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "feed.interestCategory";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        id = stream.readInt32(exception);
        title = stream.readString(exception);
        if (hasFlag(flags, FLAG_0)) {
            emoji = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            emoji_document_id = stream.readInt64(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, emoji != null);
        flags = setFlag(flags, FLAG_1, emoji_document_id != 0);
        stream.writeInt32(flags);
        stream.writeInt32(id);
        stream.writeString(title);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(emoji);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt64(emoji_document_id);
        }
    }
}
