// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_account_PasskeyRegistrationOptions extends TLObject {
    public static final int constructor = 0xe16b5ce1;

    public TLGen_DataJSON options;

    public static TLGen_account_PasskeyRegistrationOptions TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_account_PasskeyRegistrationOptions result = TLGen_account_PasskeyRegistrationOptions.constructor != constructor ? null : new TLGen_account_PasskeyRegistrationOptions();
        return TLdeserialize("account.passkeyRegistrationOptions", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "account.passkeyRegistrationOptions";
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
