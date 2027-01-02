// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_payments_SavedInfo extends TLObject {
    public static final int constructor = 0xfb8fe43c;

    private int flags;
    public boolean has_saved_credentials;
    public TLGen_PaymentRequestedInfo saved_info;

    public static TLGen_payments_SavedInfo TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_payments_SavedInfo result = TLGen_payments_SavedInfo.constructor != constructor ? null : new TLGen_payments_SavedInfo();
        return TLdeserialize("payments.savedInfo", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "payments.savedInfo";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        has_saved_credentials = hasFlag(flags, FLAG_1);
        if (hasFlag(flags, FLAG_0)) {
            saved_info = TLGen_PaymentRequestedInfo.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, has_saved_credentials);
        flags = setFlag(flags, FLAG_0, saved_info != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            saved_info.serializeToStream(stream);
        }
    }
}
