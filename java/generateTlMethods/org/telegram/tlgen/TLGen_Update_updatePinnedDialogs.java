// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_Update_updatePinnedDialogs extends TLGen_Update {
    public static final int constructor = 0xfa0f3ca2;

    private int flags;
    public int folder_id;
    public ArrayList<TLGen_DialogPeer> order;

    @Override
    public String getName() {
        return "updatePinnedDialogs";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_1)) {
            folder_id = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_0)) {
            order = Vector.deserialize(stream, TLGen_DialogPeer::TLdeserialize, exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, order != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt32(folder_id);
        }
        if (hasFlag(flags, FLAG_0)) {
            Vector.serialize(stream, order);
        }
    }
}
