// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_account_getSavedMusicIds extends TLMethod<TLGen_account_SavedMusicIds> {
    public static final int constructor = 0xe09d5faf;

    public long hash;

    @Override
    public String getName() {
        return "account.getSavedMusicIds";
    }

    @Override
    public TLGen_account_SavedMusicIds deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_account_SavedMusicIds.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(hash);
    }
}
