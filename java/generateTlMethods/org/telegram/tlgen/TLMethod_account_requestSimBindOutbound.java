// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_account_requestSimBindOutbound extends TLMethod<TLGen_account_SimBindChallenge> {
    public static final int constructor = 0xe4c9dede;

    @Override
    public String getName() {
        return "account.requestSimBindOutbound";
    }

    @Override
    public TLGen_account_SimBindChallenge deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_account_SimBindChallenge.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
