// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public class TLGen_MessageAction_messageActionPaymentSentMe extends TLGen_MessageAction {
    public static final int constructor = 0xffa00ccc;

    public boolean recurring_used;
    public byte[] payload;
    public TLGen_PaymentRequestedInfo info;
    public String shipping_option_id;
    public TLGen_PaymentCharge charge;

    @Override
    public String getName() {
        return "messageActionPaymentSentMe";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        recurring_init = hasFlag(flags, FLAG_2);
        recurring_used = hasFlag(flags, FLAG_3);
        currency = stream.readString(exception);
        total_amount = stream.readInt64(exception);
        payload = stream.readByteArray(exception);
        if (hasFlag(flags, FLAG_0)) {
            info = TLGen_PaymentRequestedInfo.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            shipping_option_id = stream.readString(exception);
        }
        charge = TLGen_PaymentCharge.TLdeserialize(stream, stream.readInt32(exception), exception);
        if (hasFlag(flags, FLAG_4)) {
            subscription_until_date = stream.readInt32(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_2, recurring_init);
        flags = setFlag(flags, FLAG_3, recurring_used);
        stream.writeInt32(flags);
        stream.writeString(currency);
        stream.writeInt64(total_amount);
        stream.writeByteArray(payload);
        if (hasFlag(flags, FLAG_0)) {
            info.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeString(shipping_option_id);
        }
        charge.serializeToStream(stream);
        if (hasFlag(flags, FLAG_4)) {
            stream.writeInt32(subscription_until_date);
        }
    }
}
