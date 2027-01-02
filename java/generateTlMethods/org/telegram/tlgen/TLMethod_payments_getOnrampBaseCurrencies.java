// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

public final class TLMethod_payments_getOnrampBaseCurrencies extends TLMethod<Vector.Strings> {
    public static final int constructor = 0x1c8bedf3;

    public String provider;
    public String crypto_currency;

    @Override
    public String getName() {
        return "payments.getOnrampBaseCurrencies";
    }

    @Override
    public Vector.Strings deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return Vector.TLDeserializeString(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(provider);
        stream.writeString(crypto_currency);
    }
}
