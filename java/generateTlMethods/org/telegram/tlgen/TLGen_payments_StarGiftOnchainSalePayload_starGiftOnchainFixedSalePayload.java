// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_payments_StarGiftOnchainSalePayload_starGiftOnchainFixedSalePayload extends TLGen_payments_StarGiftOnchainSalePayload {
    public static final int constructor = 0x82f9c2b7;

    private int flags;
    public String sale_address;
    public ArrayList<TLGen_payments_StarGiftOnchainOfferTxMessage> messages = new ArrayList<>();
    public ArrayList<TLGen_payments_StarGiftOnchainOfferTxMessage> gasless_messages;

    @Override
    public String getName() {
        return "payments.starGiftOnchainFixedSalePayload";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        sale_address = stream.readString(exception);
        messages = Vector.deserialize(stream, TLGen_payments_StarGiftOnchainOfferTxMessage::TLdeserialize, exception);
        if (hasFlag(flags, FLAG_0)) {
            gasless_messages = Vector.deserialize(stream, TLGen_payments_StarGiftOnchainOfferTxMessage::TLdeserialize, exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, gasless_messages != null);
        stream.writeInt32(flags);
        stream.writeString(sale_address);
        Vector.serialize(stream, messages);
        if (hasFlag(flags, FLAG_0)) {
            Vector.serialize(stream, gasless_messages);
        }
    }
}
