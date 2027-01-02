// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_OnrampQuote extends TLObject {
    public static final int constructor = 0x7a8011e9;

    public String base_currency;
    public String base_amount;
    public String crypto_currency;
    public String crypto_amount;
    public String crypto_price;
    public String fee_amount;
    public String extra_fee_amount;
    public String network_fee_amount;
    public String total_amount;
    public String payment_method;
    public int expires_date;

    public static TLGen_OnrampQuote TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_OnrampQuote result = TLGen_OnrampQuote.constructor != constructor ? null : new TLGen_OnrampQuote();
        return TLdeserialize("onrampQuote", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "onrampQuote";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        base_currency = stream.readString(exception);
        base_amount = stream.readString(exception);
        crypto_currency = stream.readString(exception);
        crypto_amount = stream.readString(exception);
        crypto_price = stream.readString(exception);
        fee_amount = stream.readString(exception);
        extra_fee_amount = stream.readString(exception);
        network_fee_amount = stream.readString(exception);
        total_amount = stream.readString(exception);
        payment_method = stream.readString(exception);
        expires_date = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(base_currency);
        stream.writeString(base_amount);
        stream.writeString(crypto_currency);
        stream.writeString(crypto_amount);
        stream.writeString(crypto_price);
        stream.writeString(fee_amount);
        stream.writeString(extra_fee_amount);
        stream.writeString(network_fee_amount);
        stream.writeString(total_amount);
        stream.writeString(payment_method);
        stream.writeInt32(expires_date);
    }
}
