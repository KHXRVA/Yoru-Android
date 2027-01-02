// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_payments_launchPrepaidGiveaway extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0x5ff58f20;

    public TLGen_InputPeer peer;
    public long giveaway_id;
    public TLGen_InputStorePaymentPurpose purpose;

    @Override
    public String getName() {
        return "payments.launchPrepaidGiveaway";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        stream.writeInt64(giveaway_id);
        purpose.serializeToStream(stream);
    }
}
