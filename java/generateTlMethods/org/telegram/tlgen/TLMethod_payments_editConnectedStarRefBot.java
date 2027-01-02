// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_payments_editConnectedStarRefBot extends TLMethod<TLGen_payments_ConnectedStarRefBots> {
    public static final int constructor = 0xe4fca4a3;

    private int flags;
    public boolean revoked;
    public TLGen_InputPeer peer;
    public String link;

    @Override
    public String getName() {
        return "payments.editConnectedStarRefBot";
    }

    @Override
    public TLGen_payments_ConnectedStarRefBots deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_payments_ConnectedStarRefBots.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, revoked);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        stream.writeString(link);
    }
}
