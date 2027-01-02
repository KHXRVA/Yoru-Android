// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

public final class TLMethod_payments_getOnrampProviders extends TLMethod<Vector<TLGen_OnrampProviderInfo>> {
    public static final int constructor = 0x3f3e00dc;

    private int flags;
    public String crypto_currency;

    @Override
    public String getName() {
        return "payments.getOnrampProviders";
    }

    @Override
    public Vector<TLGen_OnrampProviderInfo> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return Vector.TLDeserialize(stream, constructor, exception, TLGen_OnrampProviderInfo::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, crypto_currency != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(crypto_currency);
        }
    }
}
