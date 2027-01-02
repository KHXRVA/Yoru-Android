// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_payments_getOnrampAvailability extends TLMethod<TLGen_OnrampAvailability> {
    public static final int constructor = 0x2ec29951;

    private int flags;
    public String provider;
    public String crypto_currency;
    public String base_currency;

    @Override
    public String getName() {
        return "payments.getOnrampAvailability";
    }

    @Override
    public TLGen_OnrampAvailability deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_OnrampAvailability.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, base_currency != null);
        stream.writeInt32(flags);
        stream.writeString(provider);
        stream.writeString(crypto_currency);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(base_currency);
        }
    }
}
