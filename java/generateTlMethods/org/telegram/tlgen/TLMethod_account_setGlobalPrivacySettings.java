// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_account_setGlobalPrivacySettings extends TLMethod<TLGen_GlobalPrivacySettings> {
    public static final int constructor = 0x1edaaac2;

    public TLGen_GlobalPrivacySettings settings;

    @Override
    public String getName() {
        return "account.setGlobalPrivacySettings";
    }

    @Override
    public TLGen_GlobalPrivacySettings deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_GlobalPrivacySettings.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        settings.serializeToStream(stream);
    }
}
