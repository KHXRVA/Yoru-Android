// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_users_SavedMusic_savedMusic extends TLGen_users_SavedMusic {
    public static final int constructor = 0x34a2f297;

    public int count;
    public ArrayList<TLRPC.Document> documents = new ArrayList<>();

    @Override
    public String getName() {
        return "users.savedMusic";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        count = stream.readInt32(exception);
        documents = Vector.deserialize(stream, TLRPC.Document::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(count);
        Vector.serialize(stream, documents);
    }
}
