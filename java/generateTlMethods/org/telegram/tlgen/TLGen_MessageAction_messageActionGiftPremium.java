// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

public class TLGen_MessageAction_messageActionGiftPremium extends TLGen_MessageAction {
    public static final int constructor = 0x48e91302;

    public TLRPC.TL_textWithEntities message;

    @Override
    public String getName() {
        return "messageActionGiftPremium";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        currency = stream.readString(exception);
        amount = stream.readInt64(exception);
        days = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_0)) {
            cryptoCurrency = stream.readString(exception);
            cryptoAmount = stream.readInt64(exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            message = TLRPC.TL_textWithEntities.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        stream.writeString(currency);
        stream.writeInt64(amount);
        stream.writeInt32(days);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(cryptoCurrency);
            stream.writeInt64(cryptoAmount);
        }
        if (hasFlag(flags, FLAG_1)) {
            message.serializeToStream(stream);
        }
    }
}
