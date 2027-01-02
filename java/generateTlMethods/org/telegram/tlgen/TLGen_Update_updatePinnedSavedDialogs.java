// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_Update_updatePinnedSavedDialogs extends TLGen_Update {
    public static final int constructor = 0x686c85a6;

    private int flags;
    public ArrayList<TLGen_DialogPeer> order = new ArrayList<>();

    @Override
    public String getName() {
        return "updatePinnedSavedDialogs";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_0)) {
            order = Vector.deserialize(stream, TLGen_DialogPeer::TLdeserialize, exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            Vector.serialize(stream, order);
        }
    }
}
