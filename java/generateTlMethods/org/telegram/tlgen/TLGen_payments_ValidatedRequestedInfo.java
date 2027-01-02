// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_payments_ValidatedRequestedInfo extends TLObject {
    public static final int constructor = 0xd1451883;

    private int flags;
    public String id;
    public ArrayList<TLGen_ShippingOption> shipping_options = new ArrayList<>();

    public static TLGen_payments_ValidatedRequestedInfo TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_payments_ValidatedRequestedInfo result = TLGen_payments_ValidatedRequestedInfo.constructor != constructor ? null : new TLGen_payments_ValidatedRequestedInfo();
        return TLdeserialize("payments.validatedRequestedInfo", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "payments.validatedRequestedInfo";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_0)) {
            id = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            shipping_options = Vector.deserialize(stream, TLGen_ShippingOption::TLdeserialize, exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(id);
        }
        if (hasFlag(flags, FLAG_1)) {
            Vector.serialize(stream, shipping_options);
        }
    }
}
