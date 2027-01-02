// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_payments_updateStarGiftOnchainPrice extends TLMethod<TLGen_payments_StarGiftOnchainSalePayload> {
    public static final int constructor = 0xc240e3cf;

    public String slug;
    public long amount;

    @Override
    public String getName() {
        return "payments.updateStarGiftOnchainPrice";
    }

    @Override
    public TLGen_payments_StarGiftOnchainSalePayload deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_payments_StarGiftOnchainSalePayload.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(slug);
        stream.writeInt64(amount);
    }
}
