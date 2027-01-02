// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLRPC;

final class TLGen_WebPage_webPage_layer104 extends TLGen_WebPage_webPage {
    public static final int constructor = 0x5f07b4bc;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        flags &= ~(FLAG_12 | FLAG_13 | FLAG_14);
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
    }
}
