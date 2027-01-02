// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_payments_StarGiftOnchainOfferTxInitState extends TLObject {
    public static final int constructor = 0x8d6e475;

    public byte[] code;
    public byte[] data;

    public static TLGen_payments_StarGiftOnchainOfferTxInitState TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_payments_StarGiftOnchainOfferTxInitState result = TLGen_payments_StarGiftOnchainOfferTxInitState.constructor != constructor ? null : new TLGen_payments_StarGiftOnchainOfferTxInitState();
        return TLdeserialize("payments.starGiftOnchainOfferTxInitState", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "payments.starGiftOnchainOfferTxInitState";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        code = stream.readByteArray(exception);
        data = stream.readByteArray(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeByteArray(code);
        stream.writeByteArray(data);
    }
}
