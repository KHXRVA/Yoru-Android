// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_account_getPrivacy extends TLMethod<TLGen_account_PrivacyRules> {
    public static final int constructor = 0xdadbc950;

    public TLGen_InputPrivacyKey key;

    @Override
    public String getName() {
        return "account.getPrivacy";
    }

    @Override
    public TLGen_account_PrivacyRules deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_account_PrivacyRules.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        key.serializeToStream(stream);
    }
}
