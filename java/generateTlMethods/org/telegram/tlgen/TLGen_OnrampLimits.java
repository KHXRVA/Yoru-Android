// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_OnrampLimits extends TLObject {
    public static final int constructor = 0x7be2677e;

    public String base_currency;
    public String base_min_amount;
    public String base_max_amount;
    public String crypto_min_amount;
    public String crypto_max_amount;
    public String payment_method;

    public static TLGen_OnrampLimits TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_OnrampLimits result = TLGen_OnrampLimits.constructor != constructor ? null : new TLGen_OnrampLimits();
        return TLdeserialize("onrampLimits", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "onrampLimits";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        base_currency = stream.readString(exception);
        base_min_amount = stream.readString(exception);
        base_max_amount = stream.readString(exception);
        crypto_min_amount = stream.readString(exception);
        crypto_max_amount = stream.readString(exception);
        payment_method = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(base_currency);
        stream.writeString(base_min_amount);
        stream.writeString(base_max_amount);
        stream.writeString(crypto_min_amount);
        stream.writeString(crypto_max_amount);
        stream.writeString(payment_method);
    }
}
