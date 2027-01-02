// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_iv;

final class TLGen_Page_page_layer110 extends TLGen_Page_page {
    public static final int constructor = 0xae891bec;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        flags &= ~FLAG_3;
        part = hasFlag(flags, FLAG_0);
        rtl = hasFlag(flags, FLAG_1);
        v2 = hasFlag(flags, FLAG_2);
        url = stream.readString(exception);
        blocks = Vector.deserialize(stream, TL_iv.PageBlock::TLdeserialize, exception);
        photos = Vector.deserialize(stream, TLRPC.Photo::TLdeserialize, exception);
        documents = Vector.deserialize(stream, TLRPC.Document::TLdeserialize, exception);
    }
}
