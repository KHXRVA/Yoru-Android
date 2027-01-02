// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_account_getAuthorizations extends TLMethod<TLGen_account_Authorizations> {
    public static final int constructor = 0xe320c158;

    @Override
    public String getName() {
        return "account.getAuthorizations";
    }

    @Override
    public TLGen_account_Authorizations deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_account_Authorizations.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
