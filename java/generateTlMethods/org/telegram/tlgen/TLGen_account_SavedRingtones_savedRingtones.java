// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_account_SavedRingtones_savedRingtones extends TLGen_account_SavedRingtones {
    public static final int constructor = 0xc1e92cc5;

    public long hash;
    public ArrayList<TLRPC.Document> ringtones = new ArrayList<>();

    @Override
    public String getName() {
        return "account.savedRingtones";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        hash = stream.readInt64(exception);
        ringtones = Vector.deserialize(stream, TLRPC.Document::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(hash);
        Vector.serialize(stream, ringtones);
    }
}
