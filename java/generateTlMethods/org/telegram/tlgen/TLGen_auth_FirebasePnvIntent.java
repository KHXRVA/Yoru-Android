// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_auth_FirebasePnvIntent extends TLObject {
    public static final int constructor = 0xdf5ac00c;

    public String nonce;
    public String digital_credential_payload;

    public static TLGen_auth_FirebasePnvIntent TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_auth_FirebasePnvIntent result = TLGen_auth_FirebasePnvIntent.constructor != constructor ? null : new TLGen_auth_FirebasePnvIntent();
        return TLdeserialize("auth.firebasePnvIntent", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "auth.firebasePnvIntent";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        nonce = stream.readString(exception);
        digital_credential_payload = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(nonce);
        stream.writeString(digital_credential_payload);
    }
}
