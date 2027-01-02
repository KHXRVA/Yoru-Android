// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_payments_getConnectedStarRefBot extends TLMethod<TLGen_payments_ConnectedStarRefBots> {
    public static final int constructor = 0xb7d998f0;

    public TLGen_InputPeer peer;
    public TLGen_InputUser bot;

    @Override
    public String getName() {
        return "payments.getConnectedStarRefBot";
    }

    @Override
    public TLGen_payments_ConnectedStarRefBots deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_payments_ConnectedStarRefBots.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        bot.serializeToStream(stream);
    }
}
