// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_payments_StarGiftOnchainSalePayload_starGiftOnchainSalePayload extends TLGen_payments_StarGiftOnchainSalePayload {
    public static final int constructor = 0x3d1356f0;

    private int flags;
    public boolean gasless_available;
    public String nft_address;
    public long amount;
    public byte[] payload;

    @Override
    public String getName() {
        return "payments.starGiftOnchainSalePayload";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        gasless_available = hasFlag(flags, FLAG_0);
        nft_address = stream.readString(exception);
        amount = stream.readInt64(exception);
        payload = stream.readByteArray(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, gasless_available);
        stream.writeInt32(flags);
        stream.writeString(nft_address);
        stream.writeInt64(amount);
        stream.writeByteArray(payload);
    }
}
