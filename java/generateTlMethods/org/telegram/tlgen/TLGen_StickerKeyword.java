// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_StickerKeyword extends TLObject {
    public static final int constructor = 0xfcfeb29c;

    public long document_id;
    public ArrayList<String> keyword = new ArrayList<>();

    public static TLGen_StickerKeyword TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_StickerKeyword result = TLGen_StickerKeyword.constructor != constructor ? null : new TLGen_StickerKeyword();
        return TLdeserialize("stickerKeyword", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "stickerKeyword";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        document_id = stream.readInt64(exception);
        keyword = Vector.deserializeString(stream, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(document_id);
        Vector.serializeString(stream, keyword);
    }
}
