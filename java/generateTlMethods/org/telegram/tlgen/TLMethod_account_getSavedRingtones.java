// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_account_getSavedRingtones extends TLMethod<TLGen_account_SavedRingtones> {
    public static final int constructor = 0xe1902288;

    public long hash;

    @Override
    public String getName() {
        return "account.getSavedRingtones";
    }

    @Override
    public TLGen_account_SavedRingtones deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_account_SavedRingtones.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(hash);
    }
}
