// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_iv;

import java.util.ArrayList;

public final class TLGen_RichMessage extends TLObject {
    public static final int constructor = 0xbaf39d8b;

    private int flags;
    public boolean rtl;
    public boolean part;
    public ArrayList<TL_iv.PageBlock> blocks = new ArrayList<>();
    public ArrayList<TLRPC.Photo> photos = new ArrayList<>();
    public ArrayList<TLRPC.Document> documents = new ArrayList<>();

    public static TLGen_RichMessage TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_RichMessage result = TLGen_RichMessage.constructor != constructor ? null : new TLGen_RichMessage();
        return TLdeserialize("richMessage", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "richMessage";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        rtl = hasFlag(flags, FLAG_0);
        part = hasFlag(flags, FLAG_1);
        blocks = Vector.deserialize(stream, TL_iv.PageBlock::TLdeserialize, exception);
        photos = Vector.deserialize(stream, TLRPC.Photo::TLdeserialize, exception);
        documents = Vector.deserialize(stream, TLRPC.Document::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, rtl);
        flags = setFlag(flags, FLAG_1, part);
        stream.writeInt32(flags);
        Vector.serialize(stream, blocks);
        Vector.serialize(stream, photos);
        Vector.serialize(stream, documents);
    }
}
