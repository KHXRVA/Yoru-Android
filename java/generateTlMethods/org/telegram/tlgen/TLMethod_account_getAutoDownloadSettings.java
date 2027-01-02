// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_account_getAutoDownloadSettings extends TLMethod<TLGen_account_AutoDownloadSettings> {
    public static final int constructor = 0x56da0b3f;

    @Override
    public String getName() {
        return "account.getAutoDownloadSettings";
    }

    @Override
    public TLGen_account_AutoDownloadSettings deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_account_AutoDownloadSettings.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
