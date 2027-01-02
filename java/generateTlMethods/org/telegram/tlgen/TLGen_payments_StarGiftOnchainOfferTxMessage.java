// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_payments_StarGiftOnchainOfferTxMessage extends TLObject {
    public static final int constructor = 0x889c8615;

    private int flags;
    public String destination;
    public long value;
    public int mode;
    public byte[] body;
    public TLGen_payments_StarGiftOnchainOfferTxInitState init_state;

    public static TLGen_payments_StarGiftOnchainOfferTxMessage TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_payments_StarGiftOnchainOfferTxMessage result = TLGen_payments_StarGiftOnchainOfferTxMessage.constructor != constructor ? null : new TLGen_payments_StarGiftOnchainOfferTxMessage();
        return TLdeserialize("payments.starGiftOnchainOfferTxMessage", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "payments.starGiftOnchainOfferTxMessage";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        destination = stream.readString(exception);
        value = stream.readInt64(exception);
        mode = stream.readInt32(exception);
        body = stream.readByteArray(exception);
        if (hasFlag(flags, FLAG_0)) {
            init_state = TLGen_payments_StarGiftOnchainOfferTxInitState.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, init_state != null);
        stream.writeInt32(flags);
        stream.writeString(destination);
        stream.writeInt64(value);
        stream.writeInt32(mode);
        stream.writeByteArray(body);
        if (hasFlag(flags, FLAG_0)) {
            init_state.serializeToStream(stream);
        }
    }
}
