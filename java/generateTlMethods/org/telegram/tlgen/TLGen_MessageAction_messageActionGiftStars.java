// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_MessageAction_messageActionGiftStars extends TLGen_MessageAction {
    public static final int constructor = 0x45d5b021;

    public long stars;
    public String transaction_id;

    @Override
    public String getName() {
        return "messageActionGiftStars";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        currency = stream.readString(exception);
        amount = stream.readInt64(exception);
        stars = stream.readInt64(exception);
        if (hasFlag(flags, FLAG_0)) {
            cryptoCurrency = stream.readString(exception);
            cryptoAmount = stream.readInt64(exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            transaction_id = stream.readString(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        stream.writeString(currency);
        stream.writeInt64(amount);
        stream.writeInt64(stars);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(cryptoCurrency);
            stream.writeInt64(cryptoAmount);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeString(transaction_id);
        }
    }
}
