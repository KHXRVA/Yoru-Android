// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_account_confirmSimBindNative extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0x7ae5536d;

    public String nonce;
    public TLGen_InputSimStatus status;

    @Override
    public String getName() {
        return "account.confirmSimBindNative";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(nonce);
        status.serializeToStream(stream);
    }
}
