// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_PageRelatedArticle extends TLObject {
    public static final int constructor = 0xb390dc08;

    private int flags;
    public String url;
    public long webpage_id;
    public String title;
    public String description;
    public long photo_id;
    public String author;
    public int published_date;

    public static TLGen_PageRelatedArticle TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_PageRelatedArticle result = TLGen_PageRelatedArticle.constructor != constructor ? null : new TLGen_PageRelatedArticle();
        return TLdeserialize("pageRelatedArticle", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "pageRelatedArticle";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        url = stream.readString(exception);
        webpage_id = stream.readInt64(exception);
        if (hasFlag(flags, FLAG_0)) {
            title = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            description = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            photo_id = stream.readInt64(exception);
        }
        if (hasFlag(flags, FLAG_3)) {
            author = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_4)) {
            published_date = stream.readInt32(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        stream.writeString(url);
        stream.writeInt64(webpage_id);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(title);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeString(description);
        }
        if (hasFlag(flags, FLAG_2)) {
            stream.writeInt64(photo_id);
        }
        if (hasFlag(flags, FLAG_3)) {
            stream.writeString(author);
        }
        if (hasFlag(flags, FLAG_4)) {
            stream.writeInt32(published_date);
        }
    }
}
