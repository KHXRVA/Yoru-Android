// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_payments_cancelStarGiftOnchainOffer extends TLMethod<TLGen_payments_StarGiftOnchainOfferTx> {
    public static final int constructor = 0x1c12babc;

    public int offer_msg_id;

    @Override
    public String getName() {
        return "payments.cancelStarGiftOnchainOffer";
    }

    @Override
    public TLGen_payments_StarGiftOnchainOfferTx deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_payments_StarGiftOnchainOfferTx.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(offer_msg_id);
    }
}
