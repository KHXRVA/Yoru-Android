// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_auth_SentCode_sentCodePaymentRequired extends TLGen_auth_SentCode {
    public static final int constructor = 0xf8827ebf;

    public String store_product;
    public String support_email_address;
    public String support_email_subject;
    public int premium_days;
    public String currency;
    public long amount;

    @Override
    public String getName() {
        return "auth.sentCodePaymentRequired";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        store_product = stream.readString(exception);
        phone_code_hash = stream.readString(exception);
        support_email_address = stream.readString(exception);
        support_email_subject = stream.readString(exception);
        premium_days = stream.readInt32(exception);
        currency = stream.readString(exception);
        amount = stream.readInt64(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(store_product);
        stream.writeString(phone_code_hash);
        stream.writeString(support_email_address);
        stream.writeString(support_email_subject);
        stream.writeInt32(premium_days);
        stream.writeString(currency);
        stream.writeInt64(amount);
    }
}
