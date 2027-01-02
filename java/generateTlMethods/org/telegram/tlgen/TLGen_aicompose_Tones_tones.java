// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_aicompose_Tones_tones extends TLGen_aicompose_Tones {
    public static final int constructor = 0x6c9d0efe;

    public long hash;
    public ArrayList<TLGen_AiComposeTone> tones = new ArrayList<>();

    @Override
    public String getName() {
        return "aicompose.tones";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        hash = stream.readInt64(exception);
        tones = Vector.deserialize(stream, TLGen_AiComposeTone::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(hash);
        Vector.serialize(stream, tones);
        Vector.serialize(stream, users);
    }
}
