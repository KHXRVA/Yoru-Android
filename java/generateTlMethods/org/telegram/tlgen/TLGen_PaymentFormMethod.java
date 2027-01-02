// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_PaymentFormMethod extends TLObject {
    public static final int constructor = 0x88f8f21b;

    public String url;
    public String title;

    public static TLGen_PaymentFormMethod TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_PaymentFormMethod result = TLGen_PaymentFormMethod.constructor != constructor ? null : new TLGen_PaymentFormMethod();
        return TLdeserialize("paymentFormMethod", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "paymentFormMethod";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        url = stream.readString(exception);
        title = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(url);
        stream.writeString(title);
    }
}
