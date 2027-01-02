// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_DialogPeer_dialogPeerFolder extends TLGen_DialogPeer {
    public static final int constructor = 0x514519e2;

    public int folder_id;

    @Override
    public String getName() {
        return "dialogPeerFolder";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        folder_id = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(folder_id);
    }
}
