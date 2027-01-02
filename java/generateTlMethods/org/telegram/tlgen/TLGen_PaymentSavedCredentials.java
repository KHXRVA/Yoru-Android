// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_PaymentSavedCredentials extends TLObject {
    public static final int constructor = 0xcdc27a1f;

    public String id;
    public String title;

    public static TLGen_PaymentSavedCredentials TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_PaymentSavedCredentials result = TLGen_PaymentSavedCredentials.constructor != constructor ? null : new TLGen_PaymentSavedCredentials();
        return TLdeserialize("paymentSavedCredentialsCard", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "paymentSavedCredentialsCard";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        id = stream.readString(exception);
        title = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(id);
        stream.writeString(title);
    }
}
