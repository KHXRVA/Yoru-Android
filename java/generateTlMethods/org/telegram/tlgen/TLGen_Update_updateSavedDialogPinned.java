// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateSavedDialogPinned extends TLGen_Update {
    public static final int constructor = 0xaeaf9e74;

    private int flags;
    public boolean pinned;
    public TLGen_DialogPeer peer;

    @Override
    public String getName() {
        return "updateSavedDialogPinned";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        pinned = hasFlag(flags, FLAG_0);
        peer = TLGen_DialogPeer.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, pinned);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
    }
}
