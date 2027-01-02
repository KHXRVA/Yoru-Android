// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_messages_FoundStickers_foundStickers extends TLGen_messages_FoundStickers {
    public static final int constructor = 0x82c9e290;

    public int flags;
    public int next_offset;
    public long hash;
    public ArrayList<TLRPC.Document> stickers = new ArrayList<>();

    @Override
    public String getName() {
        return "messages.foundStickers";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_0)) {
            next_offset = stream.readInt32(exception);
        }
        hash = stream.readInt64(exception);
        stickers = Vector.deserialize(stream, TLRPC.Document::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt32(next_offset);
        }
        stream.writeInt64(hash);
        Vector.serialize(stream, stickers);
    }
}
