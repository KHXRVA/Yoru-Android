// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_payments_CurrencyRates extends TLObject {
    public static final int constructor = 0xbbcce4c2;

    public ArrayList<TLGen_CurrencyRate> rates = new ArrayList<>();

    public static TLGen_payments_CurrencyRates TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_payments_CurrencyRates result = TLGen_payments_CurrencyRates.constructor != constructor ? null : new TLGen_payments_CurrencyRates();
        return TLdeserialize("payments.currencyRates", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "payments.currencyRates";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        rates = Vector.deserialize(stream, TLGen_CurrencyRate::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, rates);
    }
}
