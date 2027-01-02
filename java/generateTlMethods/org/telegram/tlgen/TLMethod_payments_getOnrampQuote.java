// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_payments_getOnrampQuote extends TLMethod<TLGen_OnrampQuote> {
    public static final int constructor = 0xe06645fa;

    private int flags;
    public String provider;
    public String crypto_currency;
    public String base_currency;
    public String base_amount;
    public String crypto_amount;
    public String payment_method;

    @Override
    public String getName() {
        return "payments.getOnrampQuote";
    }

    @Override
    public TLGen_OnrampQuote deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_OnrampQuote.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, base_amount != null);
        flags = setFlag(flags, FLAG_1, crypto_amount != null);
        flags = setFlag(flags, FLAG_2, payment_method != null);
        stream.writeInt32(flags);
        stream.writeString(provider);
        stream.writeString(crypto_currency);
        stream.writeString(base_currency);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(base_amount);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeString(crypto_amount);
        }
        if (hasFlag(flags, FLAG_2)) {
            stream.writeString(payment_method);
        }
    }
}
