// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateStarsRevenueStatus extends TLGen_Update {
    public static final int constructor = 0xa584b019;

    public TLGen_Peer peer;
    public TLGen_StarsRevenueStatus status;

    @Override
    public String getName() {
        return "updateStarsRevenueStatus";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        peer = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        status = TLGen_StarsRevenueStatus.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        status.serializeToStream(stream);
    }
}
