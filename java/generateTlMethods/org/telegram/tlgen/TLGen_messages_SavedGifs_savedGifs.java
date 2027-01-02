// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_messages_SavedGifs_savedGifs extends TLGen_messages_SavedGifs {
    public static final int constructor = 0x84a02a0d;

    public long hash;
    public ArrayList<TLRPC.Document> gifs = new ArrayList<>();

    @Override
    public String getName() {
        return "messages.savedGifs";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        hash = stream.readInt64(exception);
        gifs = Vector.deserialize(stream, TLRPC.Document::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(hash);
        Vector.serialize(stream, gifs);
    }
}
