// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_LabeledPrice extends TLObject {
    public static final int constructor = 0xcb296bf8;

    public String label;
    public long amount;

    public static TLGen_LabeledPrice TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_LabeledPrice result = TLGen_LabeledPrice.constructor != constructor ? null : new TLGen_LabeledPrice();
        return TLdeserialize("labeledPrice", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "labeledPrice";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        label = stream.readString(exception);
        amount = stream.readInt64(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(label);
        stream.writeInt64(amount);
    }
}
