// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_ShippingOption extends TLObject {
    public static final int constructor = 0xb6213cdf;

    public String id;
    public String title;
    public ArrayList<TLGen_LabeledPrice> prices = new ArrayList<>();

    public static TLGen_ShippingOption TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_ShippingOption result = TLGen_ShippingOption.constructor != constructor ? null : new TLGen_ShippingOption();
        return TLdeserialize("shippingOption", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "shippingOption";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        id = stream.readString(exception);
        title = stream.readString(exception);
        prices = Vector.deserialize(stream, TLGen_LabeledPrice::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(id);
        stream.writeString(title);
        Vector.serialize(stream, prices);
    }
}
