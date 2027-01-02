// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateDialogPinned extends TLGen_Update {
    public static final int constructor = 0x6e6fe51c;

    private int flags;
    public boolean pinned;
    public int folder_id;
    public TLGen_DialogPeer peer;

    @Override
    public String getName() {
        return "updateDialogPinned";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        pinned = hasFlag(flags, FLAG_0);
        if (hasFlag(flags, FLAG_1)) {
            folder_id = stream.readInt32(exception);
        }
        peer = TLGen_DialogPeer.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, pinned);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt32(folder_id);
        }
        peer.serializeToStream(stream);
    }
}
