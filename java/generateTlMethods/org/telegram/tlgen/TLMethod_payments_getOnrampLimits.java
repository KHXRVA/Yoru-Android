// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_payments_getOnrampLimits extends TLMethod<TLGen_OnrampLimits> {
    public static final int constructor = 0x80e851fd;

    private int flags;
    public String provider;
    public String crypto_currency;
    public String base_currency;
    public String payment_method;

    @Override
    public String getName() {
        return "payments.getOnrampLimits";
    }

    @Override
    public TLGen_OnrampLimits deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_OnrampLimits.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, payment_method != null);
        stream.writeInt32(flags);
        stream.writeString(provider);
        stream.writeString(crypto_currency);
        stream.writeString(base_currency);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(payment_method);
        }
    }
}
