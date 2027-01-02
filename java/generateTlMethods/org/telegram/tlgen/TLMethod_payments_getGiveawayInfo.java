// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_payments_getGiveawayInfo extends TLMethod<TLGen_payments_GiveawayInfo> {
    public static final int constructor = 0xf4239425;

    public TLGen_InputPeer peer;
    public int msg_id;

    @Override
    public String getName() {
        return "payments.getGiveawayInfo";
    }

    @Override
    public TLGen_payments_GiveawayInfo deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_payments_GiveawayInfo.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        stream.writeInt32(msg_id);
    }
}
