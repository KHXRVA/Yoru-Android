// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_payments_sendStarGiftOnchainOffer extends TLMethod<TLGen_payments_StarGiftOnchainOfferTx> {
    public static final int constructor = 0xb57d903e;

    public String slug;
    public long amount;
    public int duration;
    public long random_id;

    @Override
    public String getName() {
        return "payments.sendStarGiftOnchainOffer";
    }

    @Override
    public TLGen_payments_StarGiftOnchainOfferTx deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_payments_StarGiftOnchainOfferTx.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(slug);
        stream.writeInt64(amount);
        stream.writeInt32(duration);
        stream.writeInt64(random_id);
    }
}
