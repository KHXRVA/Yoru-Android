// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_PaymentRequestedInfo extends TLObject {
    public static final int constructor = 0x909c3f94;

    public int flags;
    public String name;
    public String phone;
    public String email;
    public TLGen_PostAddress shipping_address;

    public static TLGen_PaymentRequestedInfo TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_PaymentRequestedInfo result = TLGen_PaymentRequestedInfo.constructor != constructor ? null : new TLGen_PaymentRequestedInfo();
        return TLdeserialize("paymentRequestedInfo", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "paymentRequestedInfo";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_0)) {
            name = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            phone = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            email = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_3)) {
            shipping_address = TLGen_PostAddress.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(name);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeString(phone);
        }
        if (hasFlag(flags, FLAG_2)) {
            stream.writeString(email);
        }
        if (hasFlag(flags, FLAG_3)) {
            shipping_address.serializeToStream(stream);
        }
    }
}
