// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_wallet_exportSecretPhrase extends TLMethod<TLGen_wallet_SecretPhraseParts> {
    public static final int constructor = 0x9077c9ac;

    private int flags;
    public TLGen_InputCheckPasswordSRP password;

    @Override
    public String getName() {
        return "wallet.exportSecretPhrase";
    }

    @Override
    public TLGen_wallet_SecretPhraseParts deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_wallet_SecretPhraseParts.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, password != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            password.serializeToStream(stream);
        }
    }
}
