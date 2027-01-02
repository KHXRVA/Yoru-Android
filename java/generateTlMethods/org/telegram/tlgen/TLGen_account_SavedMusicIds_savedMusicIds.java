// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_account_SavedMusicIds_savedMusicIds extends TLGen_account_SavedMusicIds {
    public static final int constructor = 0x998d6636;

    public ArrayList<Long> ids = new ArrayList<>();

    @Override
    public String getName() {
        return "account.savedMusicIds";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        ids = Vector.deserializeLong(stream, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serializeLong(stream, ids);
    }
}
