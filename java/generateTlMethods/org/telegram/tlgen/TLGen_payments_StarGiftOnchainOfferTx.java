// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_payments_StarGiftOnchainOfferTx extends TLObject {
    public static final int constructor = 0xfe5681cf;

    private int flags;
    public long offer_id;
    public String offer_address;
    public int expires_at;
    public TLGen_payments_StarGiftOnchainOfferTxMessage message;
    public TLGen_payments_StarGiftOnchainOfferTxMessage gasless_message;
    public long rent_budget;
    public long execution_allowance;
    public long forward_amount;
    public long fine;

    public static TLGen_payments_StarGiftOnchainOfferTx TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_payments_StarGiftOnchainOfferTx result = TLGen_payments_StarGiftOnchainOfferTx.constructor != constructor ? null : new TLGen_payments_StarGiftOnchainOfferTx();
        return TLdeserialize("payments.starGiftOnchainOfferTx", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "payments.starGiftOnchainOfferTx";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        offer_id = stream.readInt64(exception);
        offer_address = stream.readString(exception);
        expires_at = stream.readInt32(exception);
        message = TLGen_payments_StarGiftOnchainOfferTxMessage.TLdeserialize(stream, stream.readInt32(exception), exception);
        if (hasFlag(flags, FLAG_3)) {
            gasless_message = TLGen_payments_StarGiftOnchainOfferTxMessage.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_0)) {
            rent_budget = stream.readInt64(exception);
            execution_allowance = stream.readInt64(exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            forward_amount = stream.readInt64(exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            fine = stream.readInt64(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_3, gasless_message != null);
        stream.writeInt32(flags);
        stream.writeInt64(offer_id);
        stream.writeString(offer_address);
        stream.writeInt32(expires_at);
        message.serializeToStream(stream);
        if (hasFlag(flags, FLAG_3)) {
            gasless_message.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt64(rent_budget);
            stream.writeInt64(execution_allowance);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt64(forward_amount);
        }
        if (hasFlag(flags, FLAG_2)) {
            stream.writeInt64(fine);
        }
    }
}
