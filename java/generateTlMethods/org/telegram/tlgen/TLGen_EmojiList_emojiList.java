// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_EmojiList_emojiList extends TLGen_EmojiList {
    public static final int constructor = 0x7a1e11d1;

    public long hash;
    public ArrayList<Long> document_id = new ArrayList<>();

    @Override
    public String getName() {
        return "emojiList";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        hash = stream.readInt64(exception);
        document_id = Vector.deserializeLong(stream, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(hash);
        Vector.serializeLong(stream, document_id);
    }
}
