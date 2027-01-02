// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_users_getSavedMusic extends TLMethod<TLGen_users_SavedMusic> {
    public static final int constructor = 0x788d7fe3;

    public TLGen_InputUser id;
    public int offset;
    public int limit;
    public long hash;

    @Override
    public String getName() {
        return "users.getSavedMusic";
    }

    @Override
    public TLGen_users_SavedMusic deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_users_SavedMusic.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        id.serializeToStream(stream);
        stream.writeInt32(offset);
        stream.writeInt32(limit);
        stream.writeInt64(hash);
    }
}
