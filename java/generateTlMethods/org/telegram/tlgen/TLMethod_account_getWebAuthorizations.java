// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_account_getWebAuthorizations extends TLMethod<TLGen_account_WebAuthorizations> {
    public static final int constructor = 0x182e6d6f;

    @Override
    public String getName() {
        return "account.getWebAuthorizations";
    }

    @Override
    public TLGen_account_WebAuthorizations deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_account_WebAuthorizations.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
