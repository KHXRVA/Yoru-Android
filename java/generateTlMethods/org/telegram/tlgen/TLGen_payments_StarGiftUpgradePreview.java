// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_payments_StarGiftUpgradePreview extends TLObject {
    public static final int constructor = 0x3de1dfed;

    public ArrayList<TLGen_StarGiftAttribute> sample_attributes = new ArrayList<>();
    public ArrayList<TLGen_StarGiftUpgradePrice> prices = new ArrayList<>();
    public ArrayList<TLGen_StarGiftUpgradePrice> next_prices = new ArrayList<>();

    public static TLGen_payments_StarGiftUpgradePreview TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_payments_StarGiftUpgradePreview result = TLGen_payments_StarGiftUpgradePreview.constructor != constructor ? null : new TLGen_payments_StarGiftUpgradePreview();
        return TLdeserialize("payments.starGiftUpgradePreview", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "payments.starGiftUpgradePreview";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        sample_attributes = Vector.deserialize(stream, TLGen_StarGiftAttribute::TLdeserialize, exception);
        prices = Vector.deserialize(stream, TLGen_StarGiftUpgradePrice::TLdeserialize, exception);
        next_prices = Vector.deserialize(stream, TLGen_StarGiftUpgradePrice::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, sample_attributes);
        Vector.serialize(stream, prices);
        Vector.serialize(stream, next_prices);
    }
}
