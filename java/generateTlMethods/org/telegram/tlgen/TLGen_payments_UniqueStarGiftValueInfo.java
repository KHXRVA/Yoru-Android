// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_payments_UniqueStarGiftValueInfo extends TLObject {
    public static final int constructor = 0x512fe446;

    public int flags;
    public boolean last_sale_on_fragment;
    public boolean value_is_average;
    public String currency;
    public long value;
    public int initial_sale_date;
    public long initial_sale_stars;
    public long initial_sale_price;
    public int last_sale_date;
    public long last_sale_price;
    public long floor_price;
    public long average_price;
    public int listed_count;
    public int fragment_listed_count;
    public String fragment_listed_url;

    public static TLGen_payments_UniqueStarGiftValueInfo TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_payments_UniqueStarGiftValueInfo result = TLGen_payments_UniqueStarGiftValueInfo.constructor != constructor ? null : new TLGen_payments_UniqueStarGiftValueInfo();
        return TLdeserialize("payments.uniqueStarGiftValueInfo", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "payments.uniqueStarGiftValueInfo";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        last_sale_on_fragment = hasFlag(flags, FLAG_1);
        value_is_average = hasFlag(flags, FLAG_6);
        currency = stream.readString(exception);
        value = stream.readInt64(exception);
        initial_sale_date = stream.readInt32(exception);
        initial_sale_stars = stream.readInt64(exception);
        initial_sale_price = stream.readInt64(exception);
        if (hasFlag(flags, FLAG_0)) {
            last_sale_date = stream.readInt32(exception);
            last_sale_price = stream.readInt64(exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            floor_price = stream.readInt64(exception);
        }
        if (hasFlag(flags, FLAG_3)) {
            average_price = stream.readInt64(exception);
        }
        if (hasFlag(flags, FLAG_4)) {
            listed_count = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_5)) {
            fragment_listed_count = stream.readInt32(exception);
            fragment_listed_url = stream.readString(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, last_sale_on_fragment);
        flags = setFlag(flags, FLAG_6, value_is_average);
        stream.writeInt32(flags);
        stream.writeString(currency);
        stream.writeInt64(value);
        stream.writeInt32(initial_sale_date);
        stream.writeInt64(initial_sale_stars);
        stream.writeInt64(initial_sale_price);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt32(last_sale_date);
            stream.writeInt64(last_sale_price);
        }
        if (hasFlag(flags, FLAG_2)) {
            stream.writeInt64(floor_price);
        }
        if (hasFlag(flags, FLAG_3)) {
            stream.writeInt64(average_price);
        }
        if (hasFlag(flags, FLAG_4)) {
            stream.writeInt32(listed_count);
        }
        if (hasFlag(flags, FLAG_5)) {
            stream.writeInt32(fragment_listed_count);
            stream.writeString(fragment_listed_url);
        }
    }
}
