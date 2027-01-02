// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_CurrencyRate extends TLObject {
    public static final int constructor = 0x30d9743c;

    public String currency;
    public double rate;
    public String symbol;
    public String title;
    public String translatedTitle;
    public String thousandsSeparator;
    public String decimalSeparator;
    public boolean symbolLeft;
    public boolean spaceBetween;
    public boolean dropZeros;
    public int exp;

    public static TLGen_CurrencyRate TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_CurrencyRate result = TLGen_CurrencyRate.constructor != constructor ? null : new TLGen_CurrencyRate();
        return TLdeserialize("currencyRate", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "currencyRate";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        currency = stream.readString(exception);
        rate = stream.readDouble(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(currency);
        stream.writeDouble(rate);
    }
}
