// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_StarsTopupOption extends TLObject {
    public static final int constructor = 0xbd915c0;

    private int flags;
    public boolean extended;
    public long stars;
    public String store_product;
    public String currency;
    public long amount;
    public boolean loadingStorePrice;
    public boolean missingStorePrice;

    public static TLGen_StarsTopupOption TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_StarsTopupOption result = TLGen_StarsTopupOption.constructor != constructor ? null : new TLGen_StarsTopupOption();
        return TLdeserialize("starsTopupOption", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "starsTopupOption";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        extended = hasFlag(flags, FLAG_1);
        stars = stream.readInt64(exception);
        if (hasFlag(flags, FLAG_0)) {
            store_product = stream.readString(exception);
        }
        currency = stream.readString(exception);
        amount = stream.readInt64(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, extended);
        stream.writeInt32(flags);
        stream.writeInt64(stars);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(store_product);
        }
        stream.writeString(currency);
        stream.writeInt64(amount);
    }
}
