// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_account_saveAutoDownloadSettings extends TLMethod<TLEnumObject<TLGen_Bool>> {
    public static final int constructor = 0x76f36233;

    private int flags;
    public boolean low;
    public boolean high;
    public TLGen_AutoDownloadSettings settings;

    @Override
    public String getName() {
        return "account.saveAutoDownloadSettings";
    }

    @Override
    public TLEnumObject<TLGen_Bool> deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLEnumObject.TLdeserialize(stream, constructor, exception, TLGen_Bool::TLdeserialize);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, low);
        flags = setFlag(flags, FLAG_1, high);
        stream.writeInt32(flags);
        settings.serializeToStream(stream);
    }
}
