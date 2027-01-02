// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_account_registerPasskey extends TLMethod<TLGen_Passkey> {
    public static final int constructor = 0x55b41fd6;

    public TLGen_InputPasskeyCredential credential;

    @Override
    public String getName() {
        return "account.registerPasskey";
    }

    @Override
    public TLGen_Passkey deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Passkey.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        credential.serializeToStream(stream);
    }
}
