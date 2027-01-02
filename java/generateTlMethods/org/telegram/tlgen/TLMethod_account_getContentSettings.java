// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_account_getContentSettings extends TLMethod<TLGen_account_ContentSettings> {
    public static final int constructor = 0x8b9b4dae;

    @Override
    public String getName() {
        return "account.getContentSettings";
    }

    @Override
    public TLGen_account_ContentSettings deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_account_ContentSettings.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
