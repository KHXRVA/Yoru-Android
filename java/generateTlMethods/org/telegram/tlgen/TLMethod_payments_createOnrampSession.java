// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_payments_createOnrampSession extends TLMethod<TLGen_OnrampSession> {
    public static final int constructor = 0xa2197cf6;

    private int flags;
    public String provider;
    public String crypto_currency;
    public String address;
    public String payment_method;
    public String base_currency;
    public String base_amount;
    public String memo;
    public String theme;
    public String success_return_url;
    public String fail_return_url;
    public String crypto_amount;

    @Override
    public String getName() {
        return "payments.createOnrampSession";
    }

    @Override
    public TLGen_OnrampSession deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_OnrampSession.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, payment_method != null);
        flags = setFlag(flags, FLAG_1, base_currency != null);
        flags = setFlag(flags, FLAG_2, base_amount != null);
        flags = setFlag(flags, FLAG_3, memo != null);
        flags = setFlag(flags, FLAG_4, theme != null);
        flags = setFlag(flags, FLAG_5, success_return_url != null);
        flags = setFlag(flags, FLAG_6, fail_return_url != null);
        flags = setFlag(flags, FLAG_7, crypto_amount != null);
        stream.writeInt32(flags);
        stream.writeString(provider);
        stream.writeString(crypto_currency);
        stream.writeString(address);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(payment_method);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeString(base_currency);
        }
        if (hasFlag(flags, FLAG_2)) {
            stream.writeString(base_amount);
        }
        if (hasFlag(flags, FLAG_3)) {
            stream.writeString(memo);
        }
        if (hasFlag(flags, FLAG_4)) {
            stream.writeString(theme);
        }
        if (hasFlag(flags, FLAG_5)) {
            stream.writeString(success_return_url);
        }
        if (hasFlag(flags, FLAG_6)) {
            stream.writeString(fail_return_url);
        }
        if (hasFlag(flags, FLAG_7)) {
            stream.writeString(crypto_amount);
        }
    }
}
