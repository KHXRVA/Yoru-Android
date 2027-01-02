// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_payments_declineStarGiftOnchainOffer extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0x5a1186a6;

    public int offer_msg_id;

    @Override
    public String getName() {
        return "payments.declineStarGiftOnchainOffer";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(offer_msg_id);
    }
}
