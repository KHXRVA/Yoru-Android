// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_account_saveRingtone extends TLMethod<TLGen_account_SavedRingtone> {
    public static final int constructor = 0x3dea5b03;

    public TLGen_InputDocument id;
    public boolean unsave;

    @Override
    public String getName() {
        return "account.saveRingtone";
    }

    @Override
    public TLGen_account_SavedRingtone deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_account_SavedRingtone.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        id.serializeToStream(stream);
        stream.writeBool(unsave);
    }
}
