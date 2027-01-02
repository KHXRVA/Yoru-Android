// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_payments_getConnectedStarRefBots extends TLMethod<TLGen_payments_ConnectedStarRefBots> {
    public static final int constructor = 0x5869a553;

    public int flags;
    public TLGen_InputPeer peer;
    public int offset_date;
    public String offset_link;
    public int limit;

    @Override
    public String getName() {
        return "payments.getConnectedStarRefBots";
    }

    @Override
    public TLGen_payments_ConnectedStarRefBots deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_payments_ConnectedStarRefBots.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        if (hasFlag(flags, FLAG_2)) {
            stream.writeInt32(offset_date);
            stream.writeString(offset_link);
        }
        stream.writeInt32(limit);
    }
}
