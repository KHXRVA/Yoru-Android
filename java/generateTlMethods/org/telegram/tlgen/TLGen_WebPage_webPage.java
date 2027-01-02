// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

public class TLGen_WebPage_webPage extends TLGen_WebPage {
    public static final int constructor = 0xe89c45b2;

    public boolean has_large_media;
    public String embed_type;
    public int duration;

    @Override
    public String getName() {
        return "webPage";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        has_large_media = hasFlag(flags, FLAG_13);
        video_cover_photo = hasFlag(flags, FLAG_14);
        id = stream.readInt64(exception);
        url = stream.readString(exception);
        display_url = stream.readString(exception);
        hash = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_0)) {
            type = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            site_name = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            title = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_3)) {
            description = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_4)) {
            photo = TLRPC.Photo.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_5)) {
            embed_url = stream.readString(exception);
            embed_type = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_6)) {
            embed_width = stream.readInt32(exception);
            embed_height = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_7)) {
            duration = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_8)) {
            author = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_9)) {
            document = TLRPC.Document.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_10)) {
            cached_page = TLGen_Page.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_12)) {
            attributes = Vector.deserialize(stream, TLRPC.WebPageAttribute::TLdeserialize, exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_13, has_large_media);
        flags = setFlag(flags, FLAG_14, video_cover_photo);
        stream.writeInt32(flags);
        stream.writeInt64(id);
        stream.writeString(url);
        stream.writeString(display_url);
        stream.writeInt32(hash);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(type);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeString(site_name);
        }
        if (hasFlag(flags, FLAG_2)) {
            stream.writeString(title);
        }
        if (hasFlag(flags, FLAG_3)) {
            stream.writeString(description);
        }
        if (hasFlag(flags, FLAG_4)) {
            photo.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_5)) {
            stream.writeString(embed_url);
            stream.writeString(embed_type);
        }
        if (hasFlag(flags, FLAG_6)) {
            stream.writeInt32(embed_width);
            stream.writeInt32(embed_height);
        }
        if (hasFlag(flags, FLAG_7)) {
            stream.writeInt32(duration);
        }
        if (hasFlag(flags, FLAG_8)) {
            stream.writeString(author);
        }
        if (hasFlag(flags, FLAG_9)) {
            document.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_10)) {
            cached_page.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_12)) {
            Vector.serialize(stream, attributes);
        }
    }
}
