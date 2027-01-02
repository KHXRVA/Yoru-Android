// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_MessageAction_messageActionGiftTon extends TLGen_MessageAction {
    public static final int constructor = 0xa8a3c699;

    public String transaction_id;

    @Override
    public String getName() {
        return "messageActionGiftTon";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        currency = stream.readString(exception);
        amount = stream.readInt64(exception);
        cryptoCurrency = stream.readString(exception);
        cryptoAmount = stream.readInt64(exception);
        if (hasFlag(flags, FLAG_0)) {
            transaction_id = stream.readString(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        stream.writeString(currency);
        stream.writeInt64(amount);
        stream.writeString(cryptoCurrency);
        stream.writeInt64(cryptoAmount);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(transaction_id);
        }
    }
}
