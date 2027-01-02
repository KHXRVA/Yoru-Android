// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_iv;

public class TLGen_Page_page extends TLGen_Page {
    public static final int constructor = 0x98657f0d;

    @Override
    public String getName() {
        return "page";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        part = hasFlag(flags, FLAG_0);
        rtl = hasFlag(flags, FLAG_1);
        v2 = hasFlag(flags, FLAG_2);
        url = stream.readString(exception);
        blocks = Vector.deserialize(stream, TL_iv.PageBlock::TLdeserialize, exception);
        photos = Vector.deserialize(stream, TLRPC.Photo::TLdeserialize, exception);
        documents = Vector.deserialize(stream, TLRPC.Document::TLdeserialize, exception);
        if (hasFlag(flags, FLAG_3)) {
            views = stream.readInt32(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, part);
        flags = setFlag(flags, FLAG_1, rtl);
        flags = setFlag(flags, FLAG_2, v2);
        stream.writeInt32(flags);
        stream.writeString(url);
        Vector.serialize(stream, blocks);
        Vector.serialize(stream, photos);
        Vector.serialize(stream, documents);
        if (hasFlag(flags, FLAG_3)) {
            stream.writeInt32(views);
        }
    }
}
