// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_StarsGiveawayOption extends TLObject {
    public static final int constructor = 0x94ce852a;

    private int flags;
    public boolean extended;
    public boolean isDefault;
    public long stars;
    public int yearly_boosts;
    public String store_product;
    public String currency;
    public long amount;
    public ArrayList<TLGen_StarsGiveawayWinnersOption> winners = new ArrayList<>();
    public boolean loadingStorePrice;
    public boolean missingStorePrice;

    public static TLGen_StarsGiveawayOption TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_StarsGiveawayOption result = TLGen_StarsGiveawayOption.constructor != constructor ? null : new TLGen_StarsGiveawayOption();
        return TLdeserialize("starsGiveawayOption", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "starsGiveawayOption";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        extended = hasFlag(flags, FLAG_0);
        isDefault = hasFlag(flags, FLAG_1);
        stars = stream.readInt64(exception);
        yearly_boosts = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_2)) {
            store_product = stream.readString(exception);
        }
        currency = stream.readString(exception);
        amount = stream.readInt64(exception);
        winners = Vector.deserialize(stream, TLGen_StarsGiveawayWinnersOption::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, extended);
        flags = setFlag(flags, FLAG_1, isDefault);
        stream.writeInt32(flags);
        stream.writeInt64(stars);
        stream.writeInt32(yearly_boosts);
        if (hasFlag(flags, FLAG_2)) {
            stream.writeString(store_product);
        }
        stream.writeString(currency);
        stream.writeInt64(amount);
        Vector.serialize(stream, winners);
    }
}
