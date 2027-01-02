// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_account_AutoDownloadSettings extends TLObject {
    public static final int constructor = 0x63cacf26;

    public TLGen_AutoDownloadSettings low;
    public TLGen_AutoDownloadSettings medium;
    public TLGen_AutoDownloadSettings high;

    public static TLGen_account_AutoDownloadSettings TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_account_AutoDownloadSettings result = TLGen_account_AutoDownloadSettings.constructor != constructor ? null : new TLGen_account_AutoDownloadSettings();
        return TLdeserialize("account.autoDownloadSettings", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "account.autoDownloadSettings";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        low = TLGen_AutoDownloadSettings.TLdeserialize(stream, stream.readInt32(exception), exception);
        medium = TLGen_AutoDownloadSettings.TLdeserialize(stream, stream.readInt32(exception), exception);
        high = TLGen_AutoDownloadSettings.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        low.serializeToStream(stream);
        medium.serializeToStream(stream);
        high.serializeToStream(stream);
    }
}
