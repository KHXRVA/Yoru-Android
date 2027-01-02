// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_auth_PasskeyLoginOptions extends TLObject {
    public static final int constructor = 0xe2037789;

    public TLGen_DataJSON options;

    public static TLGen_auth_PasskeyLoginOptions TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_auth_PasskeyLoginOptions result = TLGen_auth_PasskeyLoginOptions.constructor != constructor ? null : new TLGen_auth_PasskeyLoginOptions();
        return TLdeserialize("auth.passkeyLoginOptions", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "auth.passkeyLoginOptions";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        options = TLGen_DataJSON.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        options.serializeToStream(stream);
    }
}
