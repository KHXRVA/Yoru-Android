// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_payments_StarGiftDepositPayload extends TLObject {
    public static final int constructor = 0x725bb4eb;

    public String nft_address;
    public byte[] payload;
    public long amount;

    public static TLGen_payments_StarGiftDepositPayload TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_payments_StarGiftDepositPayload result = TLGen_payments_StarGiftDepositPayload.constructor != constructor ? null : new TLGen_payments_StarGiftDepositPayload();
        return TLdeserialize("payments.starGiftDepositPayload", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "payments.starGiftDepositPayload";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        nft_address = stream.readString(exception);
        payload = stream.readByteArray(exception);
        amount = stream.readInt64(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(nft_address);
        stream.writeByteArray(payload);
        stream.writeInt64(amount);
    }
}
